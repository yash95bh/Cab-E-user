package com.eviort.cabeuser.NTFragment;


import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.Response;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.eviort.cabeuser.NTAdapter.UpcoimingAdapter;
import com.eviort.cabeuser.NTApplication;
import com.eviort.cabeuser.NTCustomView.NTBoldTextView;
import com.eviort.cabeuser.NTCustomView.NTTextView;
import com.eviort.cabeuser.NTHelper.LoadingDialog;
import com.eviort.cabeuser.NTHelper.SharedHelper;
import com.eviort.cabeuser.NTHelper.URLHelper;
import com.eviort.cabeuser.NTUtilites.Utilities;
import com.eviort.cabeuser.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class FragmentUpComingTrips extends Fragment {

    Activity activity;
    Context context;
    RecyclerView recyclerView;
    LoadingDialog loadingDialog;
    String cancelReason;
    Utilities utils = new Utilities();
    View rootview;
    NTBoldTextView pastTripTitle;
    NTTextView pastTripDescription;
    UpcoimingAdapter upcomingadapter;
    LinearLayout error_layout;

    public FragmentUpComingTrips() {
        // Required empty public constructor
    }


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        rootview = inflater.inflate(R.layout.fragment_up_coming_trips, container, false);
        rootview.setFocusableInTouchMode(true);
        rootview.requestFocus();
        rootview.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() == KeyEvent.ACTION_DOWN) {
                    if (keyCode == KeyEvent.KEYCODE_BACK) {

                        return true;
                    }
                }
                return false;
            }
        });
        Log.d("FragmentUpComingTrips", "FragmentUpComingTrips");
        findViewByIdAndInitialize();

      /*  if (isInternet) {
            getUpcomingList();
        }*/
        return rootview;
    }

    private void findViewByIdAndInitialize() {

        recyclerView = (RecyclerView) rootview.findViewById(R.id.recyclerView);
        pastTripTitle = (NTBoldTextView) rootview.findViewById(R.id.error_title);
        pastTripDescription = (NTTextView) rootview.findViewById(R.id.error_description);
        error_layout = (LinearLayout) rootview.findViewById(R.id.error_layout);
        pastTripTitle.setText(getActivity().getResources().getString(R.string.no_upcoming_trip));
        pastTripDescription.setText(getActivity().getResources().getString(R.string.no_upcoming_trip_desc));
        getUpcomingTrips();
    }

    private void getUpcomingTrips() {

        loadingDialog = new LoadingDialog(getActivity());
        if (loadingDialog != null)
            loadingDialog.showDialog();

        utils.PrintAPI_URL(URLHelper.GET_PAST_HISTORY, "GET");
        System.out.println("PassengerAPI Header: " + "X-Requested-With : XMLHttpRequest " + "Authorization : " + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token"));
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(URLHelper.SCHEDULED_TRIPS, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                utils.printAPI_Response(response.toString());

                if (response != null) {
                    System.out.println("Response = " + response.toString());
                    upcomingadapter = new UpcoimingAdapter(getActivity(), response);
                    //  recyclerView.setHasFixedSize(true);
                    RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(getActivity().getApplicationContext());
                     recyclerView.setLayoutManager(mLayoutManager);
                    recyclerView.setItemAnimator(new DefaultItemAnimator());

                    if (upcomingadapter != null && upcomingadapter.getItemCount() > 0) {
                        error_layout.setVisibility(View.GONE);
                        recyclerView.setAdapter(upcomingadapter);
                    } else {
                        error_layout.setVisibility(View.VISIBLE);
                    }

                } else {
                    error_layout.setVisibility(View.VISIBLE);
                }
                if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();
                try{
                String json = null;
                String Message;
                NetworkResponse response = error.networkResponse;
                if (response != null && response.data != null) {
                    try {
                        JSONObject errorObj = new JSONObject(new String(response.data));
                        System.out.println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"));
                        if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                            try {
                                 utils.showAlert(getActivity(),errorObj.optString("message"));
                            } catch (Exception e) {
                                utils.showAlert(getActivity(),getString(R.string.something_went_wrong));
                            }

                        } else if (response.statusCode == 401) {
//                            refreshAccessToken("PAST_TRIPS");
                        } else if (response.statusCode == 422) {

                            json = NTApplication.trimMessage(new String(response.data));
                            if (json != "" && json != null) {
                                utils.showAlert(getActivity(),json);
                            } else {
                                utils.showAlert(getActivity(),getString(R.string.please_try_again));
                            }
                        } else if (response.statusCode == 503) {
                            utils.showAlert(getActivity(),getString(R.string.server_down));

                        } else {
                            utils.showAlert(getActivity(),getString(R.string.please_try_again));

                        }

                    } catch (Exception e) {
                        utils.showAlert(getActivity(),getString(R.string.something_went_wrong));

                    }

                } else {
                    if (error instanceof NoConnectionError) {
                        utils.showAlert(getActivity(),getString(R.string.oops_connect_your_internet));
                    } else if (error instanceof NetworkError) {
                        utils.showAlert(getActivity(),getString(R.string.oops_connect_your_internet));
                    } else if (error instanceof TimeoutError) {
                        getUpcomingTrips();
                    }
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
                headers.put("X-localization", SharedHelper.getKey(context, "lang"));
                headers.put("X-Requested-With", "XMLHttpRequest");
                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token"));
                return headers;
            }
        };

        NTApplication.getInstance().addToRequestQueue(jsonArrayRequest);
    }


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.activity = activity;
    }

    @Override
    public void onDetach() {
        super.onDetach();
    }


}
