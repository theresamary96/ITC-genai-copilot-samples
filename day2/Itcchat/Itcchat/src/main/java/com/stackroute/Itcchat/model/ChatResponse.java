package com.stackroute.Itcchat.model;

public class ChatResponse {

    String id;
    String model;

    //generate getter and setter methods for id and model
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }

    //toString method to return id and model in json format
    @Override
    public String toString() {
        return "{" +
                "\"id\":\"" + id + "\"," +
                "\"model\":\"" + model + "\"" +
                "}";
    }

}
