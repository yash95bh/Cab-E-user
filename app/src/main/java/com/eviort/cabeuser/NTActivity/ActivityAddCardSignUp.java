package com.eviort.cabeuser.NTActivity;

import android.accounts.NetworkErrorException;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.eviort.cabeuser.NTApplication;
import com.eviort.cabeuser.NTCustomView.NTBoldTextView;
import com.eviort.cabeuser.NTCustomView.NTButton;
import com.eviort.cabeuser.NTHelper.LoadingDialog;
import com.eviort.cabeuser.NTHelper.SharedHelper;
import com.eviort.cabeuser.NTHelper.URLHelper;
import com.eviort.cabeuser.NTUtilites.Utilities;
import com.eviort.cabeuser.OnCardFormSubmitListener;
import com.eviort.cabeuser.R;
import com.eviort.cabeuser.utils.CardType;
import com.eviort.cabeuser.view.CardEditText;
import com.eviort.cabeuser.view.CardForm;
import com.eviort.cabeuser.view.SupportedCardTypesView;
import com.google.gson.JsonObject;
import com.koushikdutta.async.future.FutureCallback;
import com.koushikdutta.ion.Ion;
import com.koushikdutta.ion.Response;
import com.stripe.android.ApiResultCallback;
import com.stripe.android.Stripe;
import com.stripe.android.model.CardParams;
import com.stripe.android.model.Token;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

public class ActivityAddCardSignUp extends AppCompatActivity  implements OnCardFormSubmitListener,
        CardEditText.OnCardTypeChangedListener, View.OnClickListener {
    AppCompatActivity activity;
    Context context = ActivityAddCardSignUp.this;
    ImageView backArrow, help_month_and_year, help_cvv;
    NTButton addCard,btn_SignUp;
    NTBoldTextView btn_skip;
    String device_UDID;
    //EditText cardNumber, cvv, month_and_year;
    CardForm cardForm;
    // String Card_Token = "";
    String signup_password, signup_confirm_password, signup_mail, signup_phone,signup_firstname,signup_lastname,dial_code,signup_referral_code;
    String Card_Token = "";
    String Card_last4 = "";
    String Card_brand = "";
    String Card_cardid = "";
    String TAG = "ActivityAddCardSignUp";

    LoadingDialog loadingDialog;
    Utilities utils =new Utilities();
    private static final CardType[] SUPPORTED_CARD_TYPES = { CardType.VISA, CardType.MASTERCARD};

    /*  private static final CardType[] SUPPORTED_CARD_TYPES = { CardType.VISA, CardType.MASTERCARD, CardType.DISCOVER,
              CardType.AMEX, CardType.DINERS_CLUB, CardType.JCB, CardType.MAESTRO, CardType.UNIONPAY,
              CardType.HIPER, CardType.HIPERCARD };*/
    private SupportedCardTypesView mSupportedCardTypesView;
    static final Pattern CODE_PATTERN = Pattern
            .compile("([0-9]{0,4})|([0-9]{4}-)+|([0-9]{4}-[0-9]{0,4})+");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setTheme(R.style.NTtheme);
        setContentView(R.layout.activity_add_card_register);
        device_UDID = android.provider.Settings.Secure.getString(getContentResolver(), android.provider.Settings.Secure.ANDROID_ID);
        findViewByIdAndInitialize();
        setCLickListeners();
        loadingDialog= new LoadingDialog(ActivityAddCardSignUp.this);
        try {
            Intent intent = getIntent();
            if (intent != null) {
                signup_firstname=  getIntent().getExtras().getString("signup_firstname");
                signup_lastname=  getIntent().getExtras().getString("signup_lastname");
                //   signup_password= getIntent().getExtras().getString("signup_password");
                //   signup_confirm_password=  getIntent().getExtras().getString("signup_confirm_password");
                signup_mail=  getIntent().getExtras().getString("signup_mail");
                //  signup_referral_code=getIntent().getExtras().getString("signup_refer_code");
                signup_phone=  getIntent().getExtras().getString("signup_phone");
                dial_code= getIntent().getExtras().getString("dial_code");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        //getSignUpData(" "," "," "," ");
        getCardToken();
    }

    private void setCLickListeners() {
        backArrow.setOnClickListener(this);
        btn_skip.setOnClickListener(this);
        btn_SignUp.setOnClickListener(this);
    }

    private void getCardToken(){
        utils.PrintAPI_URL(URLHelper.GET_CARD_TOKEN,"GET");
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, URLHelper.GET_CARD_TOKEN, null, new com.android.volley.Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                Log.d("TAG", "onResponse: ");
                URLHelper.STRIPE_TOKEN = response.optString("publishable_key");
                Log.e("TAG",response.optString("publishable_key"));
            }
        }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                try{
//                    getCardToken();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }){
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("X-localization", SharedHelper.getKey(context, "lang"));
                headers.put("X-Requested-With", "XMLHttpRequest");
                // headers.put("Authorization",""+SharedHelper.getKey(context, "token_type")+" "+SharedHelper.getKey(context, "access_token"));
                return headers;
            }
        };
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest);
    }

    public void displayMessage(String toastString) {
    /*    Snackbar.make(getCurrentFocus(), toastString, Snackbar.LENGTH_SHORT)
                .setAction("Action", null).show();*/
        Toast.makeText(context, ""+toastString, Toast.LENGTH_SHORT).show();
    }

    private void addCardToAccountinsignup(final String cardToken, final String Card_cardid, final String Card_last4, final String Card_brand) {
        if (loadingDialog != null)
            loadingDialog.showDialog();
        JSONObject object = new JSONObject();
        try {
            object.put("stripe_token", cardToken);
            object.put("last4", Card_last4);
            object.put("brand", Card_brand);
            object.put("card_id", Card_cardid);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        utils.PrintAPI_URL(URLHelper.ADD_CARD_TO_ACCOUNT_API, object.toString());

        final JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, URLHelper.ADD_CARD_TO_ACCOUNT_API, object, new com.android.volley.Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {

                if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();
                if(response!=null){
                    utils.print("SendRequestResponse", response.toString());
                    if(response.optString("message").equals("Card Added")){
                        try {
                            utils.print("SendRequestResponse", response.toString());
                            getPassengerDetails();
                        } catch (Exception e1) {
                            e1.printStackTrace();
                        }
                    }else {
                        Utilities.commonAlert(context,response.optString("message"));
                    }
                }
            }
        }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();
                try {
                    String json = null;
                    String Message;
                    NetworkResponse response = error.networkResponse;
                    if (response != null && response.data != null) {

                        try {
                            JSONObject errorObj = new JSONObject(new String(response.data));
                            System.out.println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"));
                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                                try {
                                    displayMessage(errorObj.optString("message"));
                                } catch (Exception e) {
                                    displayMessage(getString(R.string.something_went_wrong));
                                }

                            } else if (response.statusCode == 401) {
                                displayMessage(getString(R.string.something_went_wrong));
                                // displayMessage(errorObj.optString("message"));
//                            refreshAccessToken("PAST_TRIPS");
                            } else if (response.statusCode == 422) {

                                json = NTApplication.trimMessage(new String(response.data));
                                if (json != "" && json != null) {
                                    displayMessage(json);
                                } else {
                                    displayMessage(getString(R.string.please_try_again));
                                }
                            } else if (response.statusCode == 503) {
                                displayMessage(getString(R.string.server_down));

                            } else {
                                displayMessage(getString(R.string.please_try_again));

                            }

                        } catch (Exception e) {
                            displayMessage(getString(R.string.something_went_wrong));

                        }

                    } else {
                        displayMessage(getString(R.string.please_try_again));

                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(context, context.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();

                }
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("X-localization", "en");
                headers.put("Content-Type", "application/json");
                headers.put("X-Requested-With", "XMLHttpRequest");
                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token"));
                return headers;
            }
        };
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest);
    }

    public void addCardToAccount(final String cardToken, final String Card_cardid, final String Card_last4, final String Card_brand) {
        JsonObject json = new JsonObject();
        json.addProperty("stripe_token", cardToken);
        json.addProperty("last4", Card_last4);
        json.addProperty("brand", Card_brand);
        json.addProperty("card_id", Card_cardid);

        utils.PrintAPI_URL(URLHelper.ADD_CARD_TO_ACCOUNT_API,json.toString());
        Ion.with(this)
                .load(URLHelper.ADD_CARD_TO_ACCOUNT_API)
                .addHeader("X-localization", SharedHelper.getKey(context, "lang"))
                .addHeader("X-Requested-With", "XMLHttpRequest")
                .addHeader("Authorization", SharedHelper.getKey(ActivityAddCardSignUp.this, "token_type") + " " + SharedHelper.getKey(context, "access_token"))
                .setJsonObjectBody(json)
                .asString()
                .withResponse()
                .setCallback(new FutureCallback<Response<String>>() {
                    @Override
                    public void onCompleted(Exception e, Response<String> response) {
                        // response contains both the headers and the string result
                        if ((loadingDialog != null) && (loadingDialog.isShowing()))
                            loadingDialog.hideDialog();

                        if (e != null) {
                            if (e instanceof NetworkErrorException) {
                                displayMessage(getString(R.string.please_try_again));
                            }
                            if (e instanceof TimeoutException) {
                                addCardToAccount(Card_Token,Card_cardid,Card_last4,Card_brand);
                            }
                            return;
                        }

                        if (response != null){
                            if (response.getHeaders().code() == 200) {
                                try {

                                    utils.print("SendRequestResponse", response.toString());
                                    JSONObject jsonObject = new JSONObject(response.getResult());
                                    Toast.makeText(ActivityAddCardSignUp.this, jsonObject.optString("message"), Toast.LENGTH_SHORT).show();
                                    Intent resultIntent = new Intent();
                                    resultIntent.putExtra("isAdded", true);
                                    setResult(Activity.RESULT_OK, resultIntent);
                                    finish();

                                } catch (Exception e1) {
                                    e1.printStackTrace();
                                }
                                loadingDialog.hideDialog();
                            }else if (response.getHeaders().code() == 500){
                                try {
                                    JSONObject jsonObject = new JSONObject(response.getResult());
                                    Toast.makeText(ActivityAddCardSignUp.this, jsonObject.optString("message"), Toast.LENGTH_SHORT).show();
                                } catch (JSONException e1) {
                                    try {
                                        JSONObject jsonObject = new JSONObject(response.getResult());
                                        Toast.makeText(ActivityAddCardSignUp.this, jsonObject.optString("error"), Toast.LENGTH_SHORT).show();
                                    } catch (JSONException e2) {
                                        e2.printStackTrace();
                                    }
                                    e1.printStackTrace();
                                }
                            }else if (response.getHeaders().code() == 401){
                                loadingDialog.hideDialog();
                                //refreshAccessToken();
                            }
                        }
                    }
                });

       /* JSONObject object = new JSONObject();
        try{
            object.put("stripe_token", cardToken);

        }catch (Exception e){
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, URLHelper.ADD_CARD_TO_ACCOUNT_API, object , new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                utils.print("SendRequestResponse",response.toString());
                if ((customDialog != null)&& (customDialog.isShowing()))
                customDialog.dismiss();
               // onBackPressed();
                Intent resultIntent = new Intent();
                resultIntent.putExtra("isAdded", true);
                setResult(Activity.RESULT_OK, resultIntent);
                finish();
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                if ((customDialog != null)&& (customDialog.isShowing()))
                customDialog.dismiss();
                String json = null;
                String Message;
                NetworkResponse response = error.networkResponse;
                if(response != null && response.data != null){

                    try {
                        JSONObject errorObj = new JSONObject(new String(response.data));

                        if(response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500){
                            try{
                                displayMessage(errorObj.getString("message"));
                            }catch (Exception e){
                                displayMessage(errorObj.optString("error"));
                                //displayMessage(getString(R.string.something_went_wrong));
                            }
                            utils.print("MyTest",""+errorObj.toString());
                        }else if(response.statusCode == 401){
                            refreshAccessToken();
                        }else if(response.statusCode == 422){

                            json = trimMessage(new String(response.data));
                            if(json !="" && json != null) {
                                displayMessage(json);
                            }else{
                                displayMessage(getString(R.string.please_try_again));
                            }
                        }else if(response.statusCode == 503){
                            displayMessage(getString(R.string.server_down));
                        }else{
                            displayMessage(getString(R.string.please_try_again));
                        }

                    }catch (Exception e){
                        displayMessage(getString(R.string.something_went_wrong));
                    }

                }else{
                    displayMessage(getString(R.string.please_try_again));
                }
            }
        }){
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("X-Requested-With", "XMLHttpRequest");
                headers.put("Authorization",""+SharedHelper.getKey(context, "token_type")+" "+SharedHelper.getKey(context, "access_token"));
                return headers;
            }
        };

        AppController.getInstance().addToRequestQueue(jsonObjectRequest);*/
    }

    private void findViewByIdAndInitialize() {
        context = ActivityAddCardSignUp.this;
        activity = ActivityAddCardSignUp.this;

        backArrow = (ImageView) findViewById(R.id.btn_signup_close);
        btn_skip=(NTBoldTextView) findViewById(R.id.btn_skip);
        btn_SignUp=(NTButton) findViewById(R.id.btn_SignUp);
        mSupportedCardTypesView = findViewById(R.id.supported_card_types);
        mSupportedCardTypesView.setSupportedCardTypes(SUPPORTED_CARD_TYPES);
        cardForm = (CardForm) findViewById(R.id.card_form);
        cardForm.cardRequired(true)
                .expirationRequired(true)
                .cvvRequired(true)
                .cardholderName(CardForm.FIELD_REQUIRED)
                .postalCodeRequired(false)
                .mobileNumberRequired(false)
                .actionLabel("Add CardDetails")
                .setup(activity);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // getCardToken();
    }

    @Override
    public void onCardFormSubmit() {
      /*  if (CardForm.isValid()) {
            Toast.makeText(this, "valid", Toast.LENGTH_SHORT).show();
        } else {
            CardForm.validate();
            Toast.makeText(this, "invalid", Toast.LENGTH_SHORT).show();
        }*/
    }

    @Override
    public void onCardTypeChanged(CardType cardType) {
        if (cardType == CardType.EMPTY) {
            mSupportedCardTypesView.setSupportedCardTypes(SUPPORTED_CARD_TYPES);
        } else {
            mSupportedCardTypesView.setSelected(cardType);
        }
    }


    @Override
    public void onClick(View v) {
        int id = v.getId();
        Intent i;
        switch (id) {
            case R.id.btn_signup_close:
                onBackPressed();
                break;
            case R.id.btn_skip:
                //getSignUpData(" "," "," "," ");
                SharedHelper.putKey(context, "signup_number", signup_phone);
                SharedHelper.putKey(context, "signup_first", "first");
                SharedHelper.putKey(context, "signup_only", "first");
                getPassengerDetails();
                break;
            case R.id.btn_SignUp:
                int Exp_month = Integer.parseInt(cardForm.getExpirationMonth());
                if(cardForm.getCardNumber() == null || cardForm.getExpirationMonth() == null || cardForm.getExpirationYear() == null || cardForm.getCvv() == null ){
                    if ((loadingDialog != null)&& (loadingDialog.isShowing()))
                        loadingDialog.hideDialog();
                    displayMessage(getString(R.string.enter_card_details));
                }else if(Exp_month>12){
                    displayMessage(getString(R.string.enter_Month));

                }else {
                    if (cardForm.getCardNumber().equals("") || cardForm.getExpirationMonth().equals("") || cardForm.getExpirationYear().equals("") || cardForm.getCvv().equals("")) {
                        if ((loadingDialog != null) && (loadingDialog.isShowing()))
                            loadingDialog.hideDialog();
                        displayMessage(getString(R.string.enter_card_details));
                    } else {
                        if (loadingDialog != null)
                            loadingDialog.showDialog();
                        String cardNumber = cardForm.getCardNumber();
                        int month = Integer.parseInt(cardForm.getExpirationMonth());
                        int year = Integer.parseInt(cardForm.getExpirationYear());
                        String cvv = cardForm.getCvv();
                        utils.print("MyTest", "CardDetails Number: " + cardNumber + "Month: " + month + " Year: " + year);

                        CardParams card = new CardParams(cardNumber, month, year, cvv);
                        try {
                            Stripe stripe = new Stripe(context, URLHelper.STRIPE_TOKEN);

                            stripe.createCardToken(card, new ApiResultCallback<Token>() {
                                        @SuppressLint("WrongConstant")
                                        public void onSuccess(Token token) {
                                            // Send token to your server
                                            if ((loadingDialog != null) && (loadingDialog.isShowing()))
                                                loadingDialog.hideDialog();
                                            System.out.println("PassengerAPI CardToken : " + token.getId() + token.getCard().getLast4());
                                            Card_Token = token.getId();
                                            Card_cardid = token.getCard().getId();
                                            Card_last4 = token.getCard().getLast4();
                                            Card_brand = token.getCard().getBrand().toString();
                                            SharedHelper.putKey(context, "cardid", Card_cardid);
                                            Log.e("", "onResponse: " + Card_cardid);
                                            Log.e("", "onResponse1: " + Card_last4);
                                            Log.e("", "onResponse2: " + Card_brand);

                                            //  token.getCard().getId();
                                            Log.e("", "onResponse: " + token);
                                            System.out.println("PassengerAPI CardToken : " + token.getId() + Card_brand + " " + Card_brand);

                                            SharedHelper.putKey(context, "signup_number", signup_phone);

                                            //  Card_cardid=token.
                                            try {
                                                addCardToAccountinsignup(Card_Token,Card_cardid,Card_last4,Card_brand);
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                        }

                                        public void onError(Exception error) {
                                            // Show localized error message
                                            displayMessage(getString(R.string.enter_card_details));
                                            if ((loadingDialog != null) && (loadingDialog.isShowing()))
                                                loadingDialog.hideDialog();
                                        }
                                    }
                            );
                        } catch (Exception e) {
                            e.printStackTrace();
                            if ((loadingDialog != null) && (loadingDialog.isShowing()))
                                loadingDialog.hideDialog();
                        }
                    }
                }

                break;

        }

    }

    private void getPassengerDetails() {
        utils.PrintAPI_URL(URLHelper.GET_PROFILE_DETAILS, "GET");
        if (loadingDialog != null)
            loadingDialog.showDialog();
        final JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, URLHelper.GET_PROFILE_DETAILS, null, new com.android.volley.Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                utils.printAPI_Response(response.toString());
                if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();
                if (response != null) {
                    SharedHelper.putKey(context, "loggedIn", "true");
                    SharedHelper.putKey(context, "wallet_balance", response.optString("wallet_balance"));
                    SharedHelper.putKey(context, "user_name", response.optString("name"));
                    SharedHelper.putKey(context, "user_mail", response.optString("email"));
                    SharedHelper.putKey(context, "user_mobile", response.optString("mobile"));
                    SharedHelper.putKey(context, "user_gender", response.optString("gender"));
                    SharedHelper.putKey(context, "user_picture", response.optString("picture"));
                    SharedHelper.putKey(context, "corporate_status", response.optString("corporate_status"));
                    SharedHelper.putKey(context, "corporate_user_id", response.optString("corporate_user_id"));
                    SharedHelper.putKey(context, "corporate_name", response.optString("corporate"));
                    SharedHelper.putKey(context, "corporate_ridedays", response.optString("corporate_ridedays"));
                    SharedHelper.putKey(context, "corporate_email", response.optString("corporate_email"));
                    SharedHelper.putKey(context, "corporate_phone", response.optString("corporate_phone"));
                    SharedHelper.putKey(context, "currency", response.optString("currency"));
                    SharedHelper.putKey(context, "signup_first", "first");
                    SharedHelper.putKey(context, "signup_only", "first");
                    Intent mainIntent = new Intent(ActivityAddCardSignUp.this, MainActivity.class);
                      startActivity(mainIntent);
                      overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
                      finish();
                }
            }
        },        new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();
                try {
                    String json = null;
                    String Message;
                    NetworkResponse response = error.networkResponse;
                    if (response != null && response.data != null) {

                        try {
                            JSONObject errorObj = new JSONObject(new String(response.data));
                            System.out.println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"));
                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                                try {
                                    displayMessage(errorObj.optString("message"));
                                } catch (Exception e) {
                                    displayMessage(getString(R.string.something_went_wrong));
                                }

                            } else if (response.statusCode == 401) {
                                displayMessage(getString(R.string.something_went_wrong));
                                // displayMessage(errorObj.optString("message"));
//                            refreshAccessToken("PAST_TRIPS");
                            } else if (response.statusCode == 422) {

                                json = NTApplication.trimMessage(new String(response.data));
                                if (json != "" && json != null) {
                                    displayMessage(json);
                                } else {
                                    displayMessage(getString(R.string.please_try_again));
                                }
                            } else if (response.statusCode == 503) {
                                displayMessage(getString(R.string.server_down));

                            } else {
                                displayMessage(getString(R.string.please_try_again));
                            }
                        } catch (Exception e) {
                            displayMessage(getString(R.string.something_went_wrong));
                        }
                    } else {
                        displayMessage(getString(R.string.please_try_again));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(context, context.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();
                }
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("X-localization", "en");
                headers.put("Content-Type", "application/json");
                headers.put("X-Requested-With", "XMLHttpRequest");
                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token"));
                return headers;
            }
        };
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest);
    }
}
