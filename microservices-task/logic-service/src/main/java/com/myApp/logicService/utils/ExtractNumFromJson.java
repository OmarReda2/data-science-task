package com.myApp.logicService.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractNumFromJson {

    public static Double extract(String jsonStr){
        // Now extract the number from inside the stringified dictionary
        Pattern pattern = Pattern.compile("'true':\\s*(\\d+(\\.\\d+)?)");
        Matcher matcher = pattern.matcher(jsonStr);
        double trueValue = 0.0;

        if (matcher.find()) {
            trueValue = Double.parseDouble(matcher.group(1));
        }

        return trueValue;
    }
}
