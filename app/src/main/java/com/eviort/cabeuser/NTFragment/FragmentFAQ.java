package com.eviort.cabeuser.NTFragment;


import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.eviort.cabeuser.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class FragmentFAQ extends Fragment {


    ImageView backArrow ;
    View rootview ;

    public FragmentFAQ() {
        // Required empty public constructor
    }


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        rootview =  inflater.inflate(R.layout.fragment_faq, container, false);

        findViewById();

        backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                getActivity().onBackPressed();
            }
        });
        return rootview ;
    }

    private void findViewById() {

        backArrow =(ImageView) rootview.findViewById(R.id.backArrow);
    }

}
