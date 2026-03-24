package com.wipro.bank.utils;

import java.time.Year;

public class AccountUtils {

    public static final String AccountExistscode = "001";
    public static final String AccountExistsMsg = "This user already has an account";
    public static final String Accountcreationcode = "002";
    public static final String AccountCreationMessage = "Account created successfully";
    public static final String Accountnotexistcode = "003";
    public static final String AccountnotexistMessage = "Account doe not exist";
    
    public static final String Accountfoundcode = "004";
    public static final String AccountdoundMessage = "Account does exist";
    public static final String Accountcreditcode = "005";
    public static final String Accountcreditmessage = "Money successfully credited";
    public static final String lessdebitamountcode = "006";
    public static final String lessdebitamountmessage = "Money insufficient";
    public static final String Accountdebitcode = "007";
    public static final String Accountdebitmessage = "Money successfully debited";
    public static final String insuuficientitcode = "008";
    public static final String insufficientmessage = "Money not suifficient";
    public static final String transfercode = "009";
    public static final String transfermessage = "Money transfer successful";
    public static String generateAccountNumber() {
        Year currentYear = Year.now();
        int min = 1000000;
        int max = 9999999;
        int randomNumber = (int) Math.floor(Math.random() * (max - min + 1) + min);

        String year = String.valueOf(currentYear);
        String ranNum = String.valueOf(randomNumber);

        StringBuilder accountNumber = new StringBuilder();
        return accountNumber.append(year).append(ranNum).toString();
    }
}
