package com.eviort.cabeuser.NTActivity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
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
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.stripe.android.ApiResultCallback;
import com.stripe.android.Stripe;
import com.stripe.android.model.CardParams;
import com.stripe.android.model.Token;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;


public class ActivityAddCard extends AppCompatActivity  implements OnCardFormSubmitListener,
        CardEditText.OnCardTypeChangedListener, View.OnClickListener {
    AppCompatActivity activity;
    Context context = ActivityAddCard.this;
    ImageView backArrow, help_month_and_year, help_cvv;
    NTButton addCard;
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
        setContentView(R.layout.activity_add_card);
        device_UDID = android.provider.Settings.Secure.getString(getContentResolver(), android.provider.Settings.Secure.ANDROID_ID);
        findViewByIdAndInitialize();
        setCLickListeners();
        loadingDialog = new LoadingDialog(activity);
        getCardToken();
    }

    private void setCLickListeners() {
        backArrow.setOnClickListener(this);
        btn_skip.setOnClickListener(this);
        addCard.setOnClickListener(this);

    }

    private void getCardToken(){
        utils.PrintAPI_URL(URLHelper.GET_CARD_TOKEN,"GET");
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, URLHelper.GET_CARD_TOKEN, null, new com.android.volley.Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                URLHelper.STRIPE_TOKEN = response.optString("publishable_key");
            }
        }, new com.android.volley.Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                try{
                    getCardToken();
                } catch (Exception e) {
                    e.printStackTrace();
                    // Toast.makeText(context, context.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();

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


    private void addCardToAccount(final String cardToken, final String Card_cardid, final String Card_last4, final String Card_brand) {
        if (loadingDialog != null)
            loadingDialog.showDialog();

        JSONObject object = new JSONObject();
        try {
            object.put("stripe_token", Card_Token);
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
                Utilities.printAPI_Response(response.toString());
                Utilities.print("SendRequestResponse", response.toString());
                if(response!=null){
                    if(response.optString("success").equals("1")){
                        try {
                            //JSONObject jsonObject = new JSONObject(response.getResult());
                            Toast.makeText(ActivityAddCard.this, response.optString("message"), Toast.LENGTH_SHORT).show();
                            Intent resultIntent = new Intent();
                            resultIntent.putExtra("isAdded", true);
                            setResult(Activity.RESULT_OK, resultIntent);
                            finish();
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

    private void findViewByIdAndInitialize() {
        context = ActivityAddCard.this;
        activity = ActivityAddCard.this;

        backArrow = (ImageView) findViewById(R.id.btn_close);
        btn_skip=(NTBoldTextView) findViewById(R.id.btn_skip);
        addCard=(NTButton) findViewById(R.id.add_card);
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

    private void getSignUpData(String Card_Token,String Card_last4,String Card_brand,String Card_cardid) {

        if (SharedHelper.getKey(context, "device_token") == null || SharedHelper.getKey(context, "device_token").isEmpty()) {
            FirebaseInstanceId.getInstance().getInstanceId()
                    .addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
                        @Override
                        public void onComplete(@NonNull Task<InstanceIdResult> task) {
                            if (!task.isSuccessful()) {
                                Log.w("SIGNUP", "getInstanceId failed", task.getException());
                                return;
                            }

                            // Get new Instance ID token
                            String access_token = task.getResult().getToken();

                            SharedHelper.putKey(context, "device_token", access_token);
                        }
                    });
        }
        if (loadingDialog != null)
            loadingDialog.showDialog();

        JSONObject object = new JSONObject();
        try {
            object.put("device_type", "android");
            object.put("device_token", SharedHelper.getKey(context, "device_token"));
            object.put("device_id", device_UDID);
            object.put("login_by", "manual");
            object.put("first_name", signup_firstname);
            object.put("last_name", signup_lastname);
            object.put("email", signup_mail);
            object.put("dial_code", dial_code);
            object.put("mobile", signup_phone);
//            object.put("password", signup_confirm_password);
//            object.put("refferal_code", signup_referral_code);
            //  object.put("password_confirmation", signup_confirm_password);
            object.put("card_token", Card_Token);
            object.put("card_last4", Card_last4);
            object.put("card_brand", Card_brand);
            object.put("card_cardid", Card_cardid);


        } catch (JSONException e) {
            e.printStackTrace();
        }

        utils.PrintAPI_URL(URLHelper.SIGNUP, object.toString());

        final JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, URLHelper.SIGNUP, object, new com.android.volley.Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {

                if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();
                utils.printAPI_Response(response.toString());

                System.out.println("Responseweget"+response.toString());
                if(response!=null){
                    if(response.optString("success").equals("1")){
                        Intent signInIntent = new Intent(ActivityAddCard.this, ActivitySignIn.class);
                        signInIntent.putExtra("message", response.optString("message"));
                        startActivity(signInIntent);
                        overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
                        finish();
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
//                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token"));
                return headers;
            }
        };
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        Intent i;
        switch (id) {
            case R.id.btn_close:
                onBackPressed();
                break;
            case R.id.btn_skip:
                getSignUpData(" "," "," "," ");
                break;
            case R.id.add_card:
                int Exp_month = Integer.parseInt(cardForm.getExpirationMonth());
                if( cardForm.getCardNumber() == null || cardForm.getExpirationMonth() == null || cardForm.getExpirationYear() == null || cardForm.getCvv() == null ){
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

                            stripe.createCardToken(
                                    card,
                                    new ApiResultCallback<Token>() {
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
                                            //  token.getCard().getId();
                                            Log.e("", "onResponse: " + token);
                                            //  Toast.makeText(activity,  token+" ", Toast.LENGTH_SHORT).show();
                                            System.out.println("PassengerAPI CardToken : " + token.getId() + Card_brand + " " + Card_brand);

                                            try {
                                                 addCardToAccount(Card_Token,Card_cardid,Card_last4,Card_brand);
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

}
