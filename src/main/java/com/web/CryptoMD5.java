package com.web;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class CryptoMD5 {

	public static void main(String[] args) {
		String ch="a";
		try {
			byte[] bytesOfMessage = ch.getBytes("UTF-8");
			
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] theMD5digest = md.digest(bytesOfMessage);
			
			System.out.println(theMD5digest);
			
			StringBuffer hexString = new StringBuffer();
		      
		      for (int i = 0;i<theMD5digest.length;i++) {
		         hexString.append(Integer.toHexString(0xFF & theMD5digest[i]));
		      }
		      System.out.println("Hexa format : " + hexString.toString());
			} catch (NoSuchAlgorithmException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			
			
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
