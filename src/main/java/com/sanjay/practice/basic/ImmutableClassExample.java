package com.sanjay.practice.basic;

// make class as final
// make variables as private final
// initialize variable in constructor only once
// make getter method
//  return copy of member variables

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class ImmutableClassExample {
    private final String name;
    private final List<String> userList;
    private final Map<String, String> mapCheck;
    ImmutableClassExample(String name,List<String> userList,Map<String, String> mapCheck){
        this.name=name;
        this.userList=userList;
        this.mapCheck=mapCheck;
    }
    public String getName(){
        return name;
    }

    public List<String> getUserList() {
        //return userList; // violating immutable class properties
        return new ArrayList<>(userList);
    }

    public Map<String, String> getMapCheck() {
        //return mapCheck; // violating immutable class properties
        return new HashMap<>(mapCheck);
    }
}
