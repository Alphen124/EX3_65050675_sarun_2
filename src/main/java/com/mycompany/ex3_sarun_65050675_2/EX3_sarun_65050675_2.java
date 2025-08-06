/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ex3_sarun_65050675_2;

/**
 *
 * @author Panuw
 */
import java.util.Scanner;

public class EX3_sarun_65050675_2 {
    public static void main(String[] args) {
        LiveScoreBean scoreBean = new LiveScoreBean();

        ScoreSubscriber sub1 = new ScoreSubscriber("");
        ScoreSubscriber sub2 = new ScoreSubscriber("");

        scoreBean.addPropertyChangeListener(sub1);
        scoreBean.addPropertyChangeListener(sub2);

        Scanner scanner = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print("Enter Score ");
            input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                break;
            }

            scoreBean.setScoreLine(input);
        }

        System.out.println("End Program");
    }
}
