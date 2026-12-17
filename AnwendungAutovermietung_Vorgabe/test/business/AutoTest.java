package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

class AutoTest {

	@Test
	void test() {
		String[] vonbis = {"20261130_20261203","20261204_20261212"};
		Auto auto =  new Auto("BO-OR-345","Ford","Fokus",60f,vonbis);
		BooleanSupplier bs = () -> auto.getKennzeichen().equals("BO-OR-345");
		assertTrue(bs);
	}
	
	
	@Test
	void test1() {
		Throwable exc = assertThrows(IllegalArgumentException.class, ()  ->  { new Auto("BO-OR-345","Ford","Fokus",60f,null);});
	}
	
}