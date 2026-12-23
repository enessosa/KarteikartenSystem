package helper.DAO;

import static org.junit.jupiter.api.Assertions.assertEquals;

import core.Karte;
import core.enums.RecognitionLevel;
import helper.DatabaseManager;
import java.sql.SQLException;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CardDAOTest {

    private int mathe;
    private int bio;

    @BeforeEach
    void setUp() throws SQLException {
        DatabaseManager.useDatabase("jdbc:sqlite::memory:");
        DeckDAO.createDeckDB();
        CardDAO.createCardDB();

        DeckDAO.insert("mathe");
        DeckDAO.insert("bio");
        mathe = DeckDAO.findDeck("mathe").getDeckid();
        bio = DeckDAO.findDeck("bio").getDeckid();
    }

    @AfterEach
    void tearDown() throws SQLException {
        DatabaseManager.close();
    }

    @Test
    void deleteCardOnlyRemovesTheGivenCard() throws SQLException {
        CardDAO.insert(mathe, "Definition", "erste", RecognitionLevel.BAD);
        CardDAO.insert(mathe, "Definition", "zweite", RecognitionLevel.BAD);
        CardDAO.insert(bio, "Definition", "dritte", RecognitionLevel.BAD);
        Karte toDelete = CardDAO.findByDeckId(mathe).getFirst();

        CardDAO.deleteCard(toDelete.getId());

        List<String> remaining = CardDAO.findAllCards().stream().map(Karte::getRueckseite).toList();
        assertEquals(List.of("zweite", "dritte"), remaining);
    }

    @Test
    void deleteCardWithUnknownIdChangesNothing() throws SQLException {
        CardDAO.insert(mathe, "Frage", "Antwort", RecognitionLevel.BAD);

        CardDAO.deleteCard(999);

        assertEquals(1, CardDAO.findAllCards().size());
    }

    @Test
    void loadedCardKnowsItsDeck() throws SQLException {
        CardDAO.insert(bio, "Zelle", "kleinste Einheit", RecognitionLevel.OK);

        assertEquals(bio, CardDAO.findAllCards().getFirst().getDeckid());
    }
}
