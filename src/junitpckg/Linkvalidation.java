package junitpckg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.junit.Test;

public class Linkvalidation {
	String url="https://www.google.com/?zx=1762406909879&no_sw_cr=1";
	@Test
	public void linktest() throws URISyntaxException, IOException
	{
		URI ob=new URI(url);
		URL link=ob.toURL();
		HttpURLConnection con=(HttpURLConnection)link.openConnection();
		int respcode=con.getResponseCode();
		System.out.println("Response Code:"+respcode);
	}

}
