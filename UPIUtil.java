package com.tops.wallet;
public class UPIUtil {
    public static String maskUPI(String upi){
        int at = upi.indexOf("@");
        return upi.charAt(0) + "***" + upi.substring(at);
    }
}
