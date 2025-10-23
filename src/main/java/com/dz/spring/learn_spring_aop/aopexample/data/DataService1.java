package com.dz.spring.learn_spring_aop.aopexample.buisness;

import org.springframework.stereotype.Repository;

@Repository
public class DataService1 {
    public int[] retrieveData(){
        return new int[]{11,22,33,44,55,66,77};
    }
}
