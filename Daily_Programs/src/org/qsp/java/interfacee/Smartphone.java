package org.qsp.java.interfacee;

public class Smartphone implements Camera,MusicPlayer
{
    public void takephoto()
    {
    	System.out.println("Taking photo from camera");
    }
    public void PlayMusic()
    {
    	System.out.println("Playing music using smartphone");
    }
}
