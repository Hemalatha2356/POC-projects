package com.library;

public class Library {
	
	
	private int bookid;
	private String bookname;
	private String authorname;
	private double bookprice;
	public int getBookid() {
		return bookid;
	}
	public void setBookid(int bookid) {
		this.bookid = bookid;
	}
	public String getBookname() {
		return bookname;
	}
	public void setBookname(String bookname) {
		this.bookname = bookname;
	}
	public String getAuthorname() {
		return authorname;
	}
	public void setAuthorname(String authorname) {
		this.authorname = authorname;
	}
	public double getBookprice() {
		return bookprice;
	}
	public void setBookprice(double bookprice) {
		this.bookprice = bookprice;
	}
	public Library(int bookid, String bookname, String authorname, double bookprice) {
		super();
		this.bookid = bookid;
		this.bookname = bookname;
		this.authorname = authorname;
		this.bookprice = bookprice;
	}
	public void display() {
		System.out.println("Library [bookid=" + bookid + ", bookname=" + bookname + ", authorname=" + authorname + ", bookprice="
				+ bookprice + "]");
	}
	
}
