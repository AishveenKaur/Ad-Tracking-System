package org.example.service;

public class BillingService {

    public double calculateCost(long impressions, double cpmRate){
        return (impressions/1000)*cpmRate;
    }
}
