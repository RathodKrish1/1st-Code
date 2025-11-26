//Guess the word from the given letter.

import java.util.*;

class Game {
	Scanner sc = new Scanner(System.in);
	String name;
	int age;
	void name_age(){
		System.out.print("Enter Your Name : ");
		name = sc.nextLine();
		
		System.out.print("Enter Your Age : ");
		age = sc.nextInt();
	}
    void input1() {
        Game obj1 = new Game();
        Scanner sc = new Scanner(System.in);
        int num[][] = {{0,0,0,0},{0,0,0,0},{0,0,0,0,0}};
        String guess;
		int i;
        while(true){
			i=0;
			if(num[0][0]>0&&num[0][1]>0&&num[0][2]>0&&num[0][3]>0){
				break;
			}
            System.out.print("Enter the word making by this character (S , O , T , L) : ");
            guess = sc.nextLine();
            obj1.easy(guess,num,i);
        }
		char yn,ny;
		System.out.println();
		System.out.print("Do You Want to Play 2nd Level ? [ Yes(Y)/No(N) ] : ");
		yn = sc.next().charAt(0);
		sc.nextLine();
		System.out.println();
		System.out.println();
		if(yn=='Y' || yn=='y'){
			while(true){
				i=1;
				if(num[1][0]>0&&num[1][1]>0&&num[1][2]>0&&num[1][3]>0){
					break;
				}
				System.out.print("Enter the word making by this character (S , O , E , V , L) : ");
				guess = sc.nextLine();
				obj1.easy(guess,num,i);
        	}
			System.out.println();
			System.out.print("Do You Want to Play 3rd Level ? [ Yes(Y)/No(N) ] : ");
			ny = sc.next().charAt(0);
			sc.nextLine();
			System.out.println();
			System.out.println();
			if(ny=='Y' || ny=='y'){
				while(true){
					i=2;
					if(num[2][0]>0&&num[2][1]>0&&num[2][2]>0&&num[2][3]>0&&num[2][4]>0){
						break;
					}
					System.out.print("Enter the word making by this character (N , R , E , A ) : ");
					guess = sc.nextLine();
					obj1.easy(guess,num,i);
				}
			}
		}
    }
	void easy(String guess,int num[][],int i){
        String [][]a = {{"slot","lot","to","lost"},{"love","sole","lose","solve"},{"near","ran","ear","are","earn"}};

        for(;i<a.length;){
			for(int j=0;j<a[i].length;j++){
				if(guess.equals(a[i][j])){
					num[i][j]++;
					if(num[i][j]>1){
						System.out.println(guess+" , Word is Repeated.");
						System.out.println();
					} else if(num[i][j]==1){
						System.out.println(guess+" , Word is Correct.");
						System.out.println();
					} 
					break;
				}
			}
			break;
        }
		
	}
	void input2() {
        Game obj2 = new Game();
        Scanner sc = new Scanner(System.in);
        int num[][] = {{0,0,0,0,0,0,0},{0,0,0,0,0,0,0},{0,0,0,0,0,0,0}};
        String guess;
		int i;
        while(true){
			i=0;
			if(num[0][0]>0&&num[0][1]>0&&num[0][2]>0&&num[0][3]>0&&num[0][4]>0&&num[0][5]>0){
				break;
			}
            System.out.print("Enter the word making by this character (E , D , R , A) : ");
            guess = sc.nextLine();
            obj2.medium(guess,num,i);
        }
		char yn,ny;
		System.out.println();
		System.out.print("Do You Want to Play 2nd Level ? [ Yes(Y)/No(N) ] : ");
		yn = sc.next().charAt(0);
		sc.nextLine();
		System.out.println();
		System.out.println();
		if(yn=='Y' || yn=='y'){
			while(true){
				i=1;
				if(num[1][0]>0&&num[1][1]>0&&num[1][2]>0&&num[1][3]>0&&num[1][4]>0&&num[1][5]>0&&num[1][6]>0){
					break;
				}
				System.out.print("Enter the word making by this character (T , R , E , N , E) : ");
				guess = sc.nextLine();
				obj2.medium(guess,num,i);
        	}
			System.out.println();
			System.out.print("Do You Want to Play 3rd Level ? [ Yes(Y)/No(N) ] : ");
			ny = sc.next().charAt(0);
			sc.nextLine();
			System.out.println();
			System.out.println();
			if(ny=='Y' || ny=='y'){
				while(true){
					i=2;
					if(num[2][0]>0&&num[2][1]>0&&num[2][2]>0&&num[2][3]>0&&num[2][4]>0&&num[2][5]>0&&num[2][6]>0){
						break;
					}
					System.out.print("Enter the word making by this character (T , E , E , H , S) : ");
					guess = sc.nextLine();
					obj2.medium(guess,num,i);
				}
			}
		}
    }
	void medium(String guess,int num[][],int i){
        String [][]a = {{"dare","are","read","ear","dear","red"},{"rent","ten","enter","net","teen","tree","tee"},{"tee","set","the","sheet","she","see","these"}};

        for(;i<a.length;){
			for(int j=0;j<a[i].length;j++){
				if(guess.equals(a[i][j])){
					num[i][j]++;
					if(num[i][j]>1){
						System.out.println(guess+" , Word is Repeated.");
						System.out.println();
					} else if(num[i][j]==1){
						System.out.println(guess+" , Word is Correct.");
						System.out.println();
					} 
					break;
				}
			}
			break;
        }
	}
	void input3() {
        Game obj3 = new Game();
        Scanner sc = new Scanner(System.in);
        int num[][] = {{0,0,0,0,0,0,0,0,0,0,0,0},{0,0,0,0,0,0,0,0,0,0,0,0},{0,0,0,0,0,0,0,0,0,0,0,0,0}};
        String guess;
		int i;
        while(true){
			i=0;
			if(num[0][0]>0&&num[0][1]>0&&num[0][2]>0&&num[0][3]>0&&num[0][4]>0&&num[0][5]>0&&num[0][6]>0&&num[0][7]>0&&num[0][8]>0&&num[0][9]>0&&num[0][10]>0&&num[0][11]>0){
				break;
			}
            System.out.print("Enter the word making by this character (R , E , A , M , B , D) : ");
            guess = sc.nextLine();
            obj3.hard(guess,num,i);
        }
		char yn,ny;
		System.out.println();
		System.out.print("Do You Want to Play 2nd Level ? [ Yes(Y)/No(N) ] : ");
		yn = sc.next().charAt(0);
		sc.nextLine();
		System.out.println();
		System.out.println();
		if(yn=='Y' || yn=='y'){
			while(true){
				i=1;
				if(num[1][0]>0&&num[1][1]>0&&num[1][2]>0&&num[1][3]>0&&num[1][4]>0&&num[1][5]>0&&num[1][6]>0&&num[1][7]>0&&num[1][8]>0&&num[1][9]>0&&num[1][10]>0){
					break;
				}
				System.out.print("Enter the word making by this character (R , A , F , C , E ) : ");
				guess = sc.nextLine();
				obj3.hard(guess,num,i);
        	}
			System.out.println();
			System.out.print("Do You Want to Play 3rd Level ? [ Yes(Y)/No(N) ] : ");
			ny = sc.next().charAt(0);
			sc.nextLine();
			System.out.println();
			System.out.println();
			if(ny=='Y' || ny=='y'){
				while(true){
					i=2;
					if(num[2][0]>0&&num[2][1]>0&&num[2][2]>0&&num[2][3]>0&&num[2][4]>0&&num[2][5]>0&&num[2][6]>0&&num[2][7]>0&&num[2][8]>0&&num[2][9]>0&&num[2][10]>0&&num[2][11]>0&&num[2][12]>0){
						break;
					}
					System.out.print("Enter the word making by this character (M , N , C , E , I , O) : ");
					guess = sc.nextLine();
					obj3.hard(guess,num,i);
				}
			}
		}
    }
	void hard(String guess,int num[][],int i){
        String [][]a = {{"arm","bear","ear","ram","bread","read","beam","amber","dream","dare","dear", "dam"},{"race","fear","face","car","era","ace","farce","cafe","arc","care", "fare"},{"coin","icon","one","once","nice","ice","mine","ion","income","come","men", "cone","mice"}};

        for(;i<a.length;){
			for(int j=0;j<a[i].length;j++){
				if(guess.equals(a[i][j])){
					num[i][j]++;
					if(num[i][j]>1){
						System.out.println(guess+" , Word is Repeated.");
						System.out.println();
					} else if(num[i][j]==1){
						System.out.println(guess+" , Word is Correct.");
						System.out.println();
					} 
					break;
				}
			}
			break;
        }
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		Game obj = new Game();
		obj.name_age();
		int choose_level;
		
		if(obj.age>=5 && obj.age<=15) {
			do{
				System.out.print("Choose The Game Level(1-Easy ,2-Medium) : ");
				choose_level = sc.nextInt();
				switch(choose_level) {
					case 1: {
						obj.input1();
						break;
					}
					case 2: {
						obj.input2();
						break;
					}
					default : {
						System.out.println("Choose The Level From 1 or 2.");
					}
				}
			} while(choose_level!=1 && choose_level!=2 );
		}
		else if(obj.age>15) {
			do{
				System.out.print("Choose The Game Level(1-Easy ,2-Medium ,3-Hard) : ");
				choose_level = sc.nextInt();
				System.out.println();
				System.out.println();
				switch(choose_level) {
					case 1: {
						obj.input1();
						break;
					}
					case 2: {
						obj.input2();
						break;
					}
					case 3: {
						obj.input3();
						break;
					}
					default : {
						System.out.println("Choose The Level From 1 to 3.");
					}
				}
			} while(choose_level!=1 && choose_level!=2 && choose_level!=3);
		}
		System.out.println();
		System.out.println();
		System.out.println("                  || I HOPE YOU ENJOY THIS WORDFINDER GAME ||");
	}
} 
