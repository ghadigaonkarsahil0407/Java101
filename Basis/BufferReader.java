package Basis;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferReader {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String name = br.readLine();
        int n = Integer.parseInt(br.readLine());
        System.out.println(n * 2);
        System.out.println(name);
    }
}