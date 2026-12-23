package gui.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import core.Deck;
import core.Karte;
import core.enums.RecognitionLevel;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;

class EditCardControllerTest {

    @Test
    void picksTheDeckOfTheCardEvenIfAnotherDeckHasTheCardId() throws IOException {
        List<Deck> decks = List.of(new Deck("aaa", 1, "2026-01-01"), new Deck("bbb", 2, "2026-01-01"));
        Karte card = new Karte(1, 2, "vorne", "hinten", RecognitionLevel.BAD);

        assertEquals("bbb", EditCardController.findDeckOfCard(decks, card).getDeckName());
    }

    @Test
    void returnsNullIfTheDeckIsMissing() throws IOException {
        List<Deck> decks = List.of(new Deck("aaa", 1, "2026-01-01"));
        Karte card = new Karte(1, 7, "vorne", "hinten", RecognitionLevel.BAD);

        assertNull(EditCardController.findDeckOfCard(decks, card));
    }
}
