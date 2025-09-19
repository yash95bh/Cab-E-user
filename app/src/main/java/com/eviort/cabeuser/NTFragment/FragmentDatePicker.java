package com.eviort.cabeuser.NTFragment;


import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.eviort.cabeuser.R;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 */
public class  FragmentDatePicker extends DialogFragment implements       View.OnClickListener {

    String dates[];
    NumberPicker datePicker, hourPicker, minutePicker;
    Button doneButton, currentTimeButton;
    Calendar rightNow = Calendar.getInstance();


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dates = getDatesFromCalender();

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Dialog getDialog = new Dialog(getActivity());
        View view = inflater.inflate(R.layout.layout_schedule_trip, container);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setOnKeyListener(new View.OnKeyListener() {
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
        datePicker = (NumberPicker) view.findViewById(R.id.custom_picker_date);
        hourPicker = (NumberPicker) view.findViewById(R.id.custom_picker_hour);
        minutePicker = (NumberPicker) view.findViewById(R.id.custom_picker_minute);
        doneButton = (Button) view.findViewById(R.id.custom_picker_set);
        // currentTimeButton = (Button) view.findViewById(R.id.);
        datePicker.setMinValue(0);
        datePicker.setMaxValue(dates.length - 1);
        Log.v("DatePicker_check",dates+"");
        datePicker.setFormatter(new NumberPicker.Formatter() {
            @Override
            public String format(int value) {
                Log.v("DatePicker_check",dates+"");
                return dates[value];
            }
        });
        datePicker.setDisplayedValues(dates);
        hourPicker.setMinValue(0);
        hourPicker.setMaxValue(23);
        hourPicker.setValue(rightNow.get(Calendar.HOUR_OF_DAY));
        minutePicker.setMinValue(0);
        minutePicker.setMaxValue(59);
        minutePicker.setValue(rightNow.get(Calendar.MINUTE));
        doneButton.setOnClickListener(this);
        //  currentTimeButton.setOnClickListener(this);
        getDialog.setTitle("choose_time");
        return view;
    }

    private String[] getDatesFromCalender() {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();

        List<String> dates = new ArrayList<String>();
        DateFormat dateFormat = new SimpleDateFormat("EEE, dd MMM");
        dates.add(dateFormat.format(c1.getTime()));

        for (int i = 0; i < 60; i++) {
            c1.add(Calendar.DATE, 1);
            dates.add(dateFormat.format(c1.getTime()));
        }
        c2.add(Calendar.DATE, -60);

        for (int i = 0; i < 60; i++) {
            c2.add(Calendar.DATE, 1);
            dates.add(dateFormat.format(c2.getTime()));
        }
        return dates.toArray(new String[dates.size() - 1]);
    }

    @Override
    public void onClick(View v) {
        Bundle args = new Bundle();
        if (v.getId() == R.id.custom_picker_set) {
            //Handle selected time and date
            Toast.makeText(getActivity(), "", Toast.LENGTH_SHORT).show();
        }

    }
}