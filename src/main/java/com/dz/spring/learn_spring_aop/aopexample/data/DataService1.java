package com.dz.spring.learn_spring_aop.aopexample.data;

import com.dz.spring.learn_spring_aop.aopexample.annotations.TrackTime;
import org.springframework.stereotype.Repository;

@Repository
public class DataService1 {
    @TrackTime
    public int[] retrieveData(){
        return new int[]{11,22,33,44,55,66,77};
    }
}
