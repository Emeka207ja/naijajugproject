package com.naijajug.saasurlshortner;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Play {
    public Optional<String> formatName(String name){
        if (name == null || name.isBlank()) return  Optional.empty();
        String fmtName = name + " hello!";
        System.out.println("formatted name: " + fmtName);
        return Optional.of(fmtName) ;
    }

    public static void main(String[] args) {
        Play play = new Play();
        List<String> names = new ArrayList<>();
        names.add("Bright");
        names.add("Quinter");
        names.add("John");
        names.add("");
        names.add(null);

//        for (String name: names){
//          Optional<String> value =  play.formatName(name);
//          if (value.isEmpty()) continue;
//        }
        System.out.println("env value: " + play.getEnv());
    }

    public String getEnv(){
       return System.getenv("USERNAME");
    }
}
