package com.eviort.cabeuser.NTUtilites;



/**
 * Created on : NOV 21, 2019
 * Author     : Felix Marshal
 */
public interface OtpReceivedInterface {
        void onOtpReceived(String otp);
        void onOtpTimeout();
}