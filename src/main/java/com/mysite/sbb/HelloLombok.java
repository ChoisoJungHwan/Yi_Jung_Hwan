package com.mysite.sbb;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class HelloLombok {
    private final String hello;
    private final int lombok;

    public static void main(String[] args) {
        // Lombok이 자동 생성한 생성자를 이용해 값 주입
        HelloLombok helloLombok = new HelloLombok("헬로", 3);

        // Lombok이 자동 생성한 getter 사용
        System.out.println(helloLombok.getHello());
        System.out.println(helloLombok.getLombok());
    }
}