package org.review;

public class Lab3 {
    public static void main(String[] args) {
        try {
            upload();
        } catch (RuntimeException failure) {
            System.out.println("4. main의 catch: 다시 던져진 예외를 받음");
            System.out.println("   예외 메시지: " + failure.getMessage());
        }

        System.out.println("5. 프로그램 종료");
    }

    private static void upload() {
        try {
            System.out.println("1. try 시작");
            store();
            System.out.println("이 문장은 실행되지 않음");
        } catch (RuntimeException failure) {
            System.out.println("3. upload의 catch로 이동");
            throw failure;
        }
    }

    private static void store() {
        System.out.println("2. store 실행 중 RuntimeException 발생");
        throw new RuntimeException("외부 저장소 업로드 실패");
    }
}

