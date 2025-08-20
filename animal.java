	class animal

	{
		void eat ()
		{
			System.out.println("i can eat");
		}
	}
		class dog5 extends animal5 
		{
		void bark()
		{
			System.out.println("barking...");}
		}
		
 class babydog extends dog5{
	void weep ()
	{
		System.out.println("weeping...");
		}
	}
	class testinheritance2
	{
		public static void main(String args[])
		{
			babydog d=new babydog();
			d.bark();
			d.eat();
		}
	}
