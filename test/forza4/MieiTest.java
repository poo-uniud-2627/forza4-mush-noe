// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: un codice che dà il primo turno a GIALLO, o a nessuno, sbaglierebbe la regola 1.
    @Test
    void cominciaRosso(){
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che non fa scendere il disco fino in fondo, o che conta male l'altezza, restituirebbe una riga diversa da 0.
    @Test
    void primoDiscoCadeInRigaZero() {
        Forza4 p = new Forza4();
        assertEquals(0, p.gioca(3));
        assertEquals(Disco.ROSSO, p.get(0, 3));
    }

    // Perché: un codice che non aumenta l'altezza della colonna metterebbe il secondo disco sopra il primo nella stessa casella.
    @Test
    void secondoDiscoSiImpilaSopraIlPrimo() {
        Forza4 p = new Forza4();
        p.gioca(0);
        assertEquals(1, p.gioca(0));
        assertEquals(Disco.GIALLO, p.get(1, 0));
    }

    // Perché: un codice che legge la colonna prima di controllarne i limiti lancerebbe un'eccezione invece di rispondere falso.
    @Test
    void colonneFuoriDallaGrigliaNonSonoValide() {
        Forza4 p = new Forza4();
        assertFalse(p.isValida(-1));
        assertFalse(p.isValida(7));
    }

    // Perché: un codice che non chiude la partita dopo il quattro in fila lascerebbe giocare ancora e passerebbe il turno.
    @Test
    void quattroInVerticaleFinisceLaPartita() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1, 0});   // ROSSO mette quattro dischi in colonna 0
        assertTrue(p.isFinita());
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertNull(p.getTurno());
        assertFalse(p.isValida(2));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(2));
    }

}
