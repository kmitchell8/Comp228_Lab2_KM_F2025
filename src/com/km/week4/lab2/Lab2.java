package com.km.week4.lab2;

import java.util.Scanner;
import java.util.Random;

public class Lab2 {

	static boolean gameContinue = true;
	static Random diceRoll = new Random();
	static int sum;
	static Scanner userSelect = new Scanner(System.in);

	public static void main(String[] args) {
		String result;

		while (gameContinue = true) {
			int dice1 = diceRoll.nextInt(6);
			int dice2 = diceRoll.nextInt(6);
			int dice3 = diceRoll.nextInt(6);
			int dice4 = diceRoll.nextInt(6);

			sum = dice1 + dice2 + dice3 + dice4;

			if (sum == 7 || sum == 11 || sum == 15 || sum == 21) {
				System.out.println("You rolled a sum of " + sum);
				System.out.println("You Win!");
				gameContinue = false;
				break;

			} else if (sum == 10 || sum == 12 || sum == 19 || sum == 20 || sum == 22 || sum == 23 || sum == 24) {
				System.out.println("You rolled a sum of " + sum);
				System.out.println("You Lose!");
				
			} else {

				result = extendedGame(sum);

				if (result == "You Win!") {
					System.out.println(result);
					gameContinue = false;
					break;
				} else if (result == "Try Again!") {
					continue;
				} else {
					System.out.println(result);
					break;
					/*System.out.println("Do you wish to continue? Y/N");
					String check = userSelect.next().toUpperCase();

					if (check == "Y") {

						gameContinue = true;
						continue;
					} else if (check == "N") {
						// System.out.println(result);
						System.out.println("Goodbye!");
						gameContinue = false;
						break;
					}*/

				}

			}
			/*
			 * if (gameContinue == true) {
			 * System.out.println("Do you wish to continue? Y/N"); String check2 =
			 * userSelect.next().toUpperCase(); if (check2 == "Y") { gameContinue = true;
			 * continue;
			 * 
			 * } else if (check2 == "N") { System.out.println("Goodbye!"); gameContinue =
			 * false; //break;
			 * 
			 * } }
			 */
		}
	}

	public static String extendedGame(int newNumber) {

		String result;
		int dice1 = diceRoll.nextInt(6);
		int dice2 = diceRoll.nextInt(6);
		int dice3 = diceRoll.nextInt(6);
		int dice4 = diceRoll.nextInt(6);

		sum = dice1 + dice2 + dice3 + dice4;
		if (sum == 13) {
			System.out.println("You rolled a sum of 13");
			result = "You Lose!";
		} else if (sum == newNumber) {
			System.out.println("Your new number was " + newNumber + " and you rolled a sum of " + sum);
			result = "You Win!";
		} else {
			result = "Try Again!";
		}

		return result;
	}
}
