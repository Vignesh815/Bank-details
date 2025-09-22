package org.bank;

public class AxisBank extends BankInfo {
	
	@Override
	public void saving() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void fixed() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		System.out.println("Deposit Amount: 26%");
	}
	
	public static void main(String[] args) {
		AxisBank a = new AxisBank();
		a.saving();
		a.fixed();
		a.deposit();
	}
}
