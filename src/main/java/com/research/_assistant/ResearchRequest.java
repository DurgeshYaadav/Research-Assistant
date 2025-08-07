package com.research._assistant;

import lombok. Data;
// The lombok which add the Relevant  getter and setter in controller class
@Data
public class ResearchRequest {
    private  String content;
    private String operation;

}
