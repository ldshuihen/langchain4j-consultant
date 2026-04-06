package com.itheima.consultant;

public class TestBreak {
    public static void main(String[] args) {
        label: for (int i = 0; i < 10; i++){
            for (int j = 0; j < 10; j++){
                if (j == 5){
                    break label;
                }
                System.out.println("j = " + j);
            }
        }
    }
}
