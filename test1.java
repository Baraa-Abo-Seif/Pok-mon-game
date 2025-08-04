import java.util.*;
public class test1 {
	//amro mohammed
	//bara aboseif
    public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
       int plyer1 = (int)(Math.random()*2);
       System.out.println( "I want  to be the very best Like no one ever was To catch them is my real test To train them is my caus I will travel across the land Searching far and wide Each Pokemon to understan The power that's inside Pokemon! Gotta catch 'em all It's you and me I know it's my destiny Pokemon! Oh, you're my best friend In a world we must defend Pokemon! Gotta catch 'em allA heart so true Our courage will pull us throughYou teach me and I'll teach you Pokemon! Gotta catch 'em all Gotta catch 'em all Every challenge along the way With courage I will face I will battle everyday To claim my rightful place Come with me, the time is right There's no better team On and on we'll win the fight It's always been our dream Pokemon! Gotta catch 'em all It's you and me I know it's my destiny Pokemon! Oh, you're my best friend In a world we must defend Pokemon! Gotta catch 'em all A heart so true Our courage will pull us through You teach me and I'll teach you Pokemon! Gotta catch 'em all Gotta catch 'em all Gotta catch 'em all");
       System.out.println("==================================");
       System.out.println( "Charmander\nType : Fire\nHealth = 30");
       System.out.println( "Squirtle\nType : Water\nHealth = 10");
       System.out.println( "===================================");
       System.out.println("Enter your pokemon \n0 = fire \n1 = water ");
       int plyer2 = s.nextInt();
       System.out.println( "===================================");
       System.out.println( "coumpetr Ppkemons");
       System.out.println( "Vulpix\nType : Fire\nHealth = 30");
       System.out.println( "Psyduck\nType : Water\nHealth = 15");
       System.out.println( "===================================");
       Pokemon p1 = new Pokemon();
       Pokemon p2 = new Pokemon();
       if(plyer1 == 0)
	   {
	   	  p1.name = "Vulpix";
	   	  p1.setHealth(30);
	   	  p1.setType("Fire");
	   }
	   if(plyer1 == 1)
	   {
	   	  p1.name = "Psyduck";
		  p1.setHealth(15);
	   	  p1.setType("Water");
	   }
       if(plyer2 == 0)
       {
		   p2.name = "Charmander";
		   p2.setHealth(30);
	   	   p2.setType("Fire");
	   }
	   if(plyer2 == 1)
	   {
		   p2.name = "Squirtle";
		   p2.setHealth(10);
	   	   p2.setType("Water");
	   }

	   if(plyer1 == 0 && plyer2 == 1)
	   {
		   System.out.println("plyer 1 type fire");
		   System.out.println("Winner plyer 2");
	   }
	   if(plyer1 == 1 && plyer2 == 0)
	   {
		   System.out.println("plyer 1 type water");
	   	   System.out.println("Winner plyer 1");
	   }
	   if(plyer1 == 0 && plyer2 == 0 || plyer1 == 1 && plyer2 == 1)
	   {
		   if(p1.health == p2.health)
		   System.out.println("plyer 1 type fire");
	   	   System.out.println("no winner");
	   	   if(p1.health > p2.health)
	   	   System.out.println("plyer 1 type water");
	   	   System.out.println("Winner plyer 1");
	   }

   }

}