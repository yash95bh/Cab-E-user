package com.eviort.cabeuser.NTFragment;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.eviort.cabeuser.NTApplication;
import com.eviort.cabeuser.NTCustomView.NTBoldTextView;
import com.eviort.cabeuser.NTCustomView.NTCircularImageView;
import com.eviort.cabeuser.NTCustomView.NTTextView;
import com.eviort.cabeuser.NTHelper.SharedHelper;
import com.eviort.cabeuser.NTHelper.URLHelper;
import com.eviort.cabeuser.NTUtilites.Utilities;
import com.eviort.cabeuser.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class FragmentRateCard extends Fragment {


    public FragmentRateCard() {

    }

    RecyclerView rv_rateCard;
    RateCardAdapter adapter;
    Utilities utils = new Utilities();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_rate_card, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rv_rateCard = (RecyclerView) view.findViewById(R.id.rv_rateCard);
        getRateCardDetails();

    }

    private void getRateCardDetails() {

        utils.PrintAPI_URL(URLHelper.RATE_CARD, "GET");
        final JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(URLHelper.RATE_CARD, null, new Response.Listener<JSONObject>() {

            @Override
            public void onResponse(JSONObject response) {

              /*  if ((loadingDialog != null) && (loadingDialog.isShowing()))
                    loadingDialog.hideDialog();*/
                utils.printAPI_Response(response.toString());
                try {
                    JSONArray jsonArray = response.getJSONArray("success");

                    adapter = new RateCardAdapter(getActivity(), jsonArray);
                    rv_rateCard.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
                    rv_rateCard.setAdapter(adapter);


                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                try {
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
//                        Toast.makeText(getActivity(), getActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show();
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

    private class RateCardAdapter extends RecyclerView.Adapter<RateCardAdapter.MyViewHolder> {

        private final FragmentActivity activity;
        private final JSONArray jsonArray;

        public RateCardAdapter(FragmentActivity activity, JSONArray jsonArray) {
            this.activity = activity;
            this.jsonArray = jsonArray;
        }

        @NonNull
        @Override
        public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            View itemView = LayoutInflater.from(viewGroup.getContext())
                    .inflate(R.layout.layout_ratecard_list, viewGroup, false);
            return new MyViewHolder(itemView);
        }

        @Override
        public void onBindViewHolder(@NonNull MyViewHolder myViewHolder, int i) {

            utils.print("Title: ", "" + jsonArray.optJSONObject(i).optString("name") + " image: " + jsonArray.optJSONObject(i).optString("image"));

            Glide.with(activity).load(jsonArray.optJSONObject(i).optString("image"))
                    .apply(new RequestOptions().placeholder(R.drawable.placeholder).dontAnimate().error(R.drawable.placeholder)).into(myViewHolder.img_serviceImage);

            myViewHolder.btv_serviceType.setText(jsonArray.optJSONObject(i).optString("name"));
            myViewHolder.tv_distance.setText(jsonArray.optJSONObject(i).optString("distance"));
            myViewHolder.tv_waiting.setText(jsonArray.optJSONObject(i).optString("waiting"));
            myViewHolder.tv_fixed.setText(jsonArray.optJSONObject(i).optString("fixed"));
        }

        @Override
        public int getItemCount() {
            return jsonArray.length();
        }

        public class MyViewHolder extends RecyclerView.ViewHolder {

            NTCircularImageView img_serviceImage;
            NTTextView tv_distance, tv_waiting, tv_fixed;
            NTBoldTextView btv_serviceType;

            public MyViewHolder(@NonNull View itemView) {
                super(itemView);

                img_serviceImage = (NTCircularImageView) itemView.findViewById(R.id.img_serviceImage);
                tv_distance = (NTTextView) itemView.findViewById(R.id.tv_distance);
                tv_waiting = (NTTextView) itemView.findViewById(R.id.tv_waiting);
                tv_fixed = (NTTextView) itemView.findViewById(R.id.tv_fixed);
                btv_serviceType = (NTBoldTextView) itemView.findViewById(R.id.btv_serviceType);


            }
        }
    }
}
