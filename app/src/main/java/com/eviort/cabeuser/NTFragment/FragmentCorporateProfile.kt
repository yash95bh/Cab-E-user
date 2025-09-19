package com.eviort.cabeuser.NTFragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTEditText
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.R

class FragmentCorporateProfile : Fragment() {
    var ll_mainLayout: LinearLayout? = null
    var ll_errorLayout: LinearLayout? = null
    var tvTitle: NTBoldTextView? = null
    var backArrow: ImageView? = null
    var tvDescription: NTTextView? = null
    var noCorporateAccount = false
    var corporate_email: NTTextView? = null
    var corporate_mobile_no: NTTextView? = null
    var corporate_report: NTTextView? = null
    var corporate_id: NTTextView? = null
    var edt_name_profile: NTTextView? = null
    var edt_name: NTTextView? = null
    var edt_email: NTTextView? = null
    var edt_phone: NTTextView? = null

    var corporate_name: NTTextView? = null
    var corporate_ridedays: NTTextView? = null
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val rootview = inflater.inflate(R.layout.fragment_corporate_profile, container, false)
        ll_mainLayout = rootview.findViewById<View>(R.id.ll_mainLayout) as LinearLayout
        ll_errorLayout = rootview.findViewById<View>(R.id.ll_errorLayout) as LinearLayout
        tvTitle = rootview.findViewById<View>(R.id.error_title) as NTBoldTextView
        tvDescription = rootview.findViewById<View>(R.id.error_description) as NTTextView
        corporate_id = rootview.findViewById<View>(R.id.corporate_id) as NTTextView
        edt_name_profile = rootview.findViewById<View>(R.id.edt_name_profile) as NTTextView
        edt_name = rootview.findViewById<View>(R.id.edt_name) as NTTextView
        backArrow = rootview.findViewById<View>(R.id.backArrow) as ImageView
        edt_email = rootview.findViewById<View>(R.id.edt_email) as NTTextView
        edt_phone = rootview.findViewById<View>(R.id.edt_phone) as NTTextView
        corporate_name = rootview.findViewById<View>(R.id.corporate_name) as NTTextView
        corporate_email = rootview.findViewById<View>(R.id.corporate_email) as NTTextView
        corporate_mobile_no = rootview.findViewById<View>(R.id.corporate_mobile_no) as NTTextView
        corporate_report = rootview.findViewById<View>(R.id.corporate_report) as NTTextView
        corporate_ridedays = rootview.findViewById<View>(R.id.corporate_ridedays) as NTTextView

        backArrow!!.setOnClickListener {
            requireActivity().onBackPressed()
        }
        println("Corporate Status = " + getKey(activity!!, "corporate_status"))
        if (getKey(activity!!, "corporate_status") == "1") {
            ll_mainLayout!!.visibility = View.VISIBLE
            ll_errorLayout!!.visibility = View.GONE
            edt_name_profile!!.text = getKey(activity!!, "corporate_name")
            edt_name!!.text = getKey(activity!!, "corporate_name")
            corporate_id!!.text = getKey(activity!!, "corporate_user_id")
            edt_email!!.text = getKey(activity!!, "corporate_email")
            edt_phone!!.text = getKey(activity!!, "corporate_phone")
            corporate_report!!.text = getKey(activity!!, "corporate_status")
            corporate_ridedays!!.text = getKey(activity!!, "corporate_ridedays")
        } else {
            ll_mainLayout!!.visibility = View.GONE
            ll_errorLayout!!.visibility = View.VISIBLE
            tvTitle!!.text = resources.getString(R.string.corp_title)
            tvDescription!!.text = resources.getString(R.string.corp_description)
        }
        return rootview

    } //    @Override
    //    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
    //        super.onViewCreated(view, savedInstanceState);
    //
    //        ll_mainLayout = (LinearLayout) view.findViewById(R.id.ll_mainLayout);
    //        ll_errorLayout = (LinearLayout) view.findViewById(R.id.ll_errorLayout);
    //        tvTitle = (NTBoldTextView) view.findViewById(R.id.error_title);
    //        tvDescription = (NTTextView) view.findViewById(R.id.error_description);
    //
    //
    //        corporate_id = (NTTextView) view.findViewById(R.id.corporate_id);
    //        corporate_name = (NTTextView) view.findViewById(R.id.corporate_name);
    //        corporate_email = (NTTextView) view.findViewById(R.id.corporate_email);
    //        corporate_mobile_no = (NTTextView) view.findViewById(R.id.corporate_mobile_no);
    //        corporate_report = (NTTextView) view.findViewById(R.id.corporate_report);
    //        corporate_ridedays = (NTTextView) view.findViewById(R.id.corporate_ridedays);
    //
    //        if (SharedHelper.getKey(getActivity(),"corporate_status").equalsIgnoreCase("1")) {
    //
    //            ll_mainLayout.setVisibility(View.VISIBLE);
    //            ll_errorLayout.setVisibility(View.GONE);
    //
    //            corporate_name.setText(SharedHelper.getKey(getActivity(),"corporate_name"));
    //            corporate_id.setText(SharedHelper.getKey(getActivity(),"corporate_user_id"));
    //            corporate_email.setText(SharedHelper.getKey(getActivity(),"corporate_email"));
    //            corporate_mobile_no.setText(SharedHelper.getKey(getActivity(),"corporate_phone"));
    //            corporate_report.setText(SharedHelper.getKey(getActivity(),"corporate_status"));
    //            corporate_ridedays.setText(SharedHelper.getKey(getActivity(),"corporate_ridedays"));
    //
    //        } else {
    //
    //            ll_mainLayout.setVisibility(View.GONE);
    //            ll_errorLayout.setVisibility(View.VISIBLE);
    //
    //            tvTitle.setText(getResources().getString(R.string.corp_title));
    //            tvDescription.setText(getResources().getString(R.string.corp_description));
    //        }
    //    }
}