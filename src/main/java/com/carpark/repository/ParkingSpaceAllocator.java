package com.carpark.repository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.PriorityQueue;
import java.util.stream.IntStream;

@Repository
@RequiredArgsConstructor
public class ParkingSpaceAllocator {
    private final int parkingSpaceCapacity;
    private final PriorityQueue<Integer> spaces = new PriorityQueue<>();

    @PostConstruct
    public void initialiseQueue() {
        IntStream.rangeClosed(1, parkingSpaceCapacity).forEach(spaces::add);
    }

    public Integer allocateSpace(){
        return spaces.poll();
    }

    public void reassignSpace(int space){
        spaces.add(space);
    }

    public boolean isSpaceAvailable(){ return spaces.peek() != null; }
}
