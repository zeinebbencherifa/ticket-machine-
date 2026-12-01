package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
		// S1 : le prix affiché correspond à l'initialisation.
	void priceIsCorrectlyInitialized() {
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
		// S2 : la balance change quand on insère de l'argent
	void insertMoneyChangesBalance() {
		machine.insertMoney(10);
		machine.insertMoney(20);
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
		// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
	void notPrintTicketIfNotEnoughMoney() {
		machine.insertMoney(PRICE - 1);
		assertFalse(machine.printTicket(), "Le ticket ne doit pas être imprimé si le montant est insuffisant");
	}

	@Test
		// S4 : on imprime le ticket si le montant inséré est suffisant
	void printTicketIfEnoughMoney() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Le ticket doit être imprimé si le montant est suffisant");
	}

	@Test
		// S5 : quand on imprime un ticket, la balance est décrémentée du prix du ticket
	void balanceDecreasesWhenTicketPrinted() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.getBalance(), "La balance doit être décrémentée du prix du ticket");
	}

	@Test
		// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void totalUpdatedOnlyWhenTicketPrinted() {
		machine.insertMoney(PRICE);
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer avant l'impression");
		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(), "Le total doit être mis à jour après l'impression");
	}

	@Test
		// S7 : refund() rend correctement la monnaie
	void refundGivesBackBalance() {
		machine.insertMoney(PRICE + 30);
		machine.printTicket();
		assertEquals(30, machine.refund(), "refund() doit rendre la monnaie restante");
	}

	@Test
		// S8 : refund() remet la balance à zéro
	void refundResetsBalance() {
		machine.insertMoney(40);
		machine.refund();
		assertEquals(0, machine.getBalance(), "refund() doit remettre la balance à zéro");
	}

	@Test
		// S9 : on ne peut pas insérer un montant négatif
	void cannotInsertNegativeAmount() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-10),
				"Insérer un montant négatif doit lever une exception");
	}

	@Test
		// S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void cannotCreateMachineWithNegativePrice() {
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1),
				"Créer une machine avec un prix négatif doit lever une exception");
	}
}