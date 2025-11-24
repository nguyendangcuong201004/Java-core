package chapter10.Lab08;

public class NegativeBalanceException extends Exception {
	public NegativeBalanceException(String message) {
//		super("Số tiền bạn rút vượt quá số dư!");
		super(message);
	}
}
