package org.qsp.java.interfacee;

public class SmartphoneDriver 
{
	public static void main(String[] args)
	{
		Smartphone s = new Smartphone();
		Camera c = s;// upcasting
		c.takephoto(); // Taking photo from camera // from camera interface
		// c.playmusic();//CTE

		MusicPlayer m = (MusicPlayer) c;// non primitive typecasting
		m.PlayMusic();//Playing music using smartphone
	}
}
