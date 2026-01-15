import java.util.Scanner;

public class ComposerBot {
	static public void main(String args[]) {
	      Scanner sc = new Scanner(System.in);

	      String strategy = sc.nextLine();
	      long seed = sc.nextLong();

	      ICompose composer;
	      if (strategy.equals("A")) composer = new ComposeA();
	      if (strategy.equals("B")) composer = new ComposeB();
	      String lick = composer.compose(seed);

	      //Print scale, chords, etc
	      System.out.println(composer.scale().name());
	      System.out.println(composer.scale().notes());
	      System.out.println(composer.scale().chords());
	      System.out.println(lick);
	}
}
