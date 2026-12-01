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
		// S1 : le prix affiché correspond à l'initialisation
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
		// S2 : la balance change quand on insère de l'argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
		// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
	void doesNotPrintTicketIfNotEnoughMoney() {
		machine.insertMoney(PRICE - 1);
		assertFalse(machine.printTicket(), "Ticket imprimé alors que le montant est insuffisant");
	}

	@Test
		// S4 : on imprime le ticket si le montant inséré est suffisant
	void printsTicketIfEnoughMoney() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Ticket non imprimé alors que le montant est suffisant");
	}

	@Test
		// S5 : quand on imprime un ticket, la balance est décrémentée du prix du ticket
	void balanceIsDecrementedAfterPrinting() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.getBalance(), "La balance n'est pas décrémentée du prix du ticket");
	}

	@Test
		// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void totalIsUpdatedOnlyAfterPrinting() {
		machine.insertMoney(PRICE);
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer avant l'impression");
		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(), "Le total n'est pas mis à jour après impression");
	}

	@Test
		// S6 (complément) : un ticket refusé ne change ni le total ni la balance
	void nothingChangesIfPrintFails() {
		machine.insertMoney(PRICE - 1);
		machine.printTicket();
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer si l'impression échoue");
		assertEquals(PRICE - 1, machine.getBalance(), "La balance ne doit pas changer si l'impression échoue");
	}

	@Test
		// Impression de plusieurs tickets à la suite
	void canPrintSeveralTicketsInARow() {
		machine.insertMoney(PRICE * 2);
		assertTrue(machine.printTicket());
		assertTrue(machine.printTicket());
		assertFalse(machine.printTicket());
		assertEquals(PRICE * 2, machine.getTotal(), "Le total est incorrect après deux tickets");
		assertEquals(0, machine.getBalance(), "La balance devrait être à zéro");
	}

	@Test
		// S7 : refund() rend correctement la monnaie
	void refundReturnsBalance() {
		machine.insertMoney(30);
		assertEquals(30, machine.refund(), "Le montant remboursé est incorrect");
	}

	@Test
		// S8 : refund() remet la balance à zéro
	void refundResetsBalance() {
		machine.insertMoney(30);
		machine.refund();
		assertEquals(0, machine.getBalance(), "La balance doit être à zéro après remboursement");
	}

	@Test
		// S9 : on ne peut pas insérer un montant négatif
	void cannotInsertNegativeAmount() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-10));
	}

	@Test
		// S9 (complément) : insérer 0 est refusé aussi (le montant doit être positif)
	void cannotInsertZero() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(0));
	}

	@Test
		// S10 : on ne peut pas créer de machine avec un prix négatif
	void cannotCreateMachineWithNegativePrice() {
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-5));
	}

	@Test
		// S10 (complément) : un prix à zéro est refusé aussi
	void cannotCreateMachineWithZeroPrice() {
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(0));
	}
}