package com.dz.spring.learn_spring_aop.aopexample.buisness;

import com.dz.spring.learn_spring_aop.aopexample.annotations.TrackTime;
import com.dz.spring.learn_spring_aop.aopexample.data.DataService1;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class BusinessService1 {

    private DataService1 dataService1;

    public BusinessService1(DataService1 dataService1) {
        this.dataService1 = dataService1;
    }

    @TrackTime
    public int calcMax(){
        int[] data = dataService1.retrieveData();
//        throw new RuntimeException("Something Went wrong!!");
        return Arrays.stream(data).max().orElse(0);
    }
}
