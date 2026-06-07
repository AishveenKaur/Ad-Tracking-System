package org.example.strategy;

import org.example.model.AdEvent;

public class RedisDeDupStrategy implements DedupStrategy{

    @Override
    public boolean isDuplicate(AdEvent event){
        return false;
    }
}
