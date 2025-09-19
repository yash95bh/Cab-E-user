package com.eviort.cabeuser.NTFragment;


import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ParseError;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.eviort.cabeuser.NTActivity.ActivityBegin;
import com.eviort.cabeuser.NTApplication;
import com.eviort.cabeuser.NTCustomView.NTButton;
import com.eviort.cabeuser.NTCustomView.NTTextView;
import com.eviort.cabeuser.NTHelper.LoadingDialog;
import com.eviort.cabeuser.NTHelper.SharedHelper;
import com.eviort.cabeuser.NTHelper.URLHelper;
import com.eviort.cabeuser.NTUtilites.Utilities;
import com.eviort.cabeuser.R;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class FragmentSetting extends Fragment implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    NTButton btn_logout;
    Switch switch_map_mode, swich_satellite_mode;
    ImageView backArrow;
    View rooview;
    LoadingDialog loadingDialog;
    Utilities utils = new Utilities();
    String logVal;

    public FragmentSetting() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rooview = inflater.inflate(R.layout.fragment_setting, container, false);

        Activity activity = getActivity();
        Context context = getActivity();

        loadingDialog = new LoadingDialog(getActivity());
        findviewById();
        setOnClickListener();

        if (SharedHelper.getKey(context, "map_mode").equals("night")) {
            switch_map_mode.setChecked(true);
        } else {
            switch_map_mode.setChecked(false);
        }

        if (SharedHelper.getKey(context, "map_type").equals("satellite")) {
            swich_satellite_mode.setChecked(true);
        } else {
            swich_satellite_mode.setChecked(false);
        }


        return rooview;
    }

    private void setOnClickListener() {

        switch_map_mode.setOnCheckedChangeListener(this);
        swich_satellite_mode.setOnCheckedChangeListener(this);

        backArrow.setOnClickListener(this);
        btn_logout.setOnClickListener(this);

        logVal = SharedHelper.getKey(getContext(), "loggedIn");
        System.out.println("logval=" + logVal);

        if (logVal.equals("false")) {
            btn_logout.setVisibility(View.GONE);
        } else {
            btn_logout.setVisibility(View.VISIBLE);
        }

    }

    private void findviewById() {

        backArrow = (ImageView) rooview.findViewById(R.id.frg_setting_backArrow);
        btn_logout = (NTButton) rooview.findViewById(R.id.btn_logout);

        switch_map_mode = (Switch) rooview.findViewById(R.id.switch_map_mode);
        swich_satellite_mode = (Switch) rooview.findViewById(R.id.switch_satellite_mode);
    }

    @Override
    public void onClick(View view) {

        int id = view.getId();
        switch (id) {
            case R.id.frg_setting_backArrow:
                getActivity().onBackPressed();
                break;

            case R.id.btn_logout:
                showLogoutDialog();
                break;

        }
    }

    @Override
    public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {


        switch (compoundButton.getId()) {
            case R.id.switch_map_mode:
                if (isChecked) {
                    SharedHelper.putKey(getActivity(), "map_mode", "night");
                } else {
                    SharedHelper.putKey(getActivity(), "map_mode", "day");
                }
                break;

            case R.id.switch_satellite_mode:
                if (isChecked) {
                    SharedHelper.putKey(getActivity(), "map_type", "satellite");
                } else {
                    SharedHelper.putKey(getActivity(), "map_type", "normal");
                }
                break;
        }

    }


    void showLogoutDialog() {
        AlertDialog.Builder builder3 = new AlertDialog.Builder(getActivity());

        LayoutInflater inflater3 = (LayoutInflater) getActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View layout3 = inflater3.inflate(R.layout.layout_alert, null);
        builder3.setCancelable(false);
        builder3.setView(layout3);
        builder3.create();

        final AlertDialog alertDialog3 = builder3.create();

        NTTextView tv_alert_title = (NTTextView) layout3.findViewById(R.id.tv_alert_title);
        NTTextView tv_alert_desc = (NTTextView) layout3.findViewById(R.id.tv_alert_desc);
        NTTextView tv_alert_okBtn = (NTTextView) layout3.findViewById(R.id.tv_alert_okBtn);
        NTTextView tv_alert_noBtn = (NTTextView) layout3.findViewById(R.id.tv_alert_noBtn);

        tv_alert_title.setText(getResources().getString(R.string.alert_logout_title));
        tv_alert_desc.setText(getResources().getString(R.string.logout_alert));
        tv_alert_okBtn.setText(getResources().getString(R.string.ok));
        tv_alert_noBtn.setText(getResources().getString(R.string.cancel));


        tv_alert_okBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout();

                alertDialog3.dismiss();

            }
        });


        tv_alert_noBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                alertDialog3.dismiss();
            }
        });

        alertDialog3.requestWindowFeature(Window.FEATURE_NO_TITLE);
        alertDialog3.getWindow().getAttributes().windowAnimations = R.style.dialog_animation;
        alertDialog3.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        alertDialog3.show();
    }


    private void logout() {


        if (loadingDialog != null)
            loadingDialog.showDialog();

        utils.PrintAPI_URL(URLHelper.LOGOUT, "GET");

        final JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(URLHelper.LOGOUT, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {

                if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();
                utils.printAPI_Response(response.toString());

                SharedHelper.putKey(getActivity(), "loggedIn", "false");
                Intent beginIntent = new Intent(getActivity(), ActivityBegin.class);
                beginIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK |
                        Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(beginIntent);

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                try{
                if (error instanceof TimeoutError) {
                    Toast.makeText(getActivity(), getActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show();
                } else if (error instanceof NoConnectionError) {
                    Toast.makeText(getActivity(), getActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show();
                } else if (error instanceof AuthFailureError) {
                    Toast.makeText(getActivity(), getActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show();
                } else if (error instanceof ServerError) {
                    Toast.makeText(getActivity(), getActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show();
                } else if (error instanceof NetworkError) {
                    Toast.makeText(getActivity(), getActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show();
                } else if (error instanceof ParseError) {
//                    Toast.makeText(getActivity(), getActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show();
                } else {

                }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(getActivity(), getResources().getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();

                }
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("X-localization", "en");
                headers.put("Content-Type", "application/json");
                headers.put("X-Requested-With", "XMLHttpRequest");
                headers.put("Authorization", "" + SharedHelper.getKey(getActivity(), "token_type") + " " + SharedHelper.getKey(getActivity(), "access_token"));
                return headers;
            }
        };
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest);


    }


    private boolean isFinishing() {
        return false;
    }

}
