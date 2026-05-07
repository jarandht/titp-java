/**
 * Import av nudvendige pakker
 */
import static javax.swing.JOptionPane.*;

public record Klient() {
    
	public static void main(String[] args){

		/**
		 * Setter basevariabler for klientprogrammet
		 */
		AbodomangRegister register;
		String[] hovedMenyKnappAlternativ = {"List alle abodomang", "Oversikt", "Registere abodomang", "Søk etter abodomang", "Avslutt"};
		String[] sokMeyKnappAlternativ = {"Kategori", "Under X månadspris", "Over X månadspris", "Abodomangnavn", "Avslutt"};
		int hovedMenyValg = 0;

		/**
		 * Variablar for hovedmeny valg
		 */
		final int HOVEDMENY_LIST_ALLE = 0;
		final int HOVEDMENY_OVERSIKT = 1;
		final int HOVEDMENY_REG_ABODOMANG = 2;
		final int HOVEDMENY_SOK = 3;
		final int HOVEDMENY_AVSLUTT = 4;

		/**
		 * Variablar for søkemeny valg
		 */
		final int SOK_KATEGORI = 0;
		final int SOK_UNDER_X = 1;
		final int SOK_OVER_X = 2;
		final int SOK_NAVN = 3;
		final int SOK_AVSLUTT = 4;

		/**
		 * Spør bruker om registernavn og oppretter registeret med 10 som startlengde
		 */
		String registerNavn = showInputDialog("Navn på abodomangregisteret:");
		register = new AbodomangRegister(registerNavn, 10);

		/**
		 * Oppretter "DUMMY" data 
		 */
		register.regNyAbodomang(new Abodomang("Netflix", 129, "Underholdning", "01.01.2024"));
		register.regNyAbodomang(new Abodomang("Spotify", 99, "Musikk", "05.02.2024"));
		register.regNyAbodomang(new Abodomang("HBO Max", 109, "Underholdning", "10.03.2024"));
		register.regNyAbodomang(new Abodomang("SATS", 399, "Trening", "15.01.2024"));
		register.regNyAbodomang(new Abodomang("VG+", 79, "Nyheter", "20.04.2024"));
		register.regNyAbodomang(new Abodomang("a", 79, "a", "20.04.2024"));

		/**
		 * Starter loop for brukermenyen til programvara
		 */
		while (hovedMenyValg != HOVEDMENY_AVSLUTT){
			hovedMenyValg = showOptionDialog(null, "God ettermiddag, kva vil du gjere i dag?", register.getRegisterNavn(), YES_NO_OPTION, INFORMATION_MESSAGE, null, hovedMenyKnappAlternativ, hovedMenyKnappAlternativ[0]);
			switch (hovedMenyValg){

				/**
				 * Lister ut alle abodomanga i ein HTML tabell
				 */
				case HOVEDMENY_LIST_ALLE:
				if (register != null){
					Abodomang[] abodomang = register.getAlleAbodomang();
					if (abodomang != null){
						String res = "Alle registrerte abodomang, du har " + register.getAntallReg() + " abodoment.\n\n" +
									"<html><table border='1' cellpadding='5'>" +
									"<tr><th>Navn</th><th>Kategori</th><th>Kostnad</th><th>Årleg kostnad</th><th>Dato</th></tr>";
						for (int i=0; i<abodomang.length; i++){
							res += "<tr>" + 
									"<td>" + abodomang[i].getNavn() + "</td>" +
									"<td>" + abodomang[i].getKategori() + "</td>" +
									"<td>" + abodomang[i].getKostnad() + "</td>" +
									"<td>" + abodomang[i].aarlegKostanad() + "</td>" +
									"<td>" + abodomang[i].getDato() + "</td>" +
									"</tr>";
						}
						res += "</table></html>";

						showMessageDialog(null,res);
					} else showMessageDialog(null, "Ingen abodomang registrert");
				} else showMessageDialog(null, "register eksisterer ikke");
				break;

				/**
				 * Viser generell statistikk om abodomanga
				 */
				case HOVEDMENY_OVERSIKT:
				if (register != null){
					Abodomang[] abodomang = register.getAlleAbodomang();
					if (abodomang != null){
								String res = "<html>" +

									"<b>Det dyraste og billegaste abonnementet:</b><br>" +
									"<table border='1' cellpadding='5'>" +
									"<tr><th>Type</th><th>Navn</th><th>Kategori</th><th>Kostnad</th><th>Årleg kostnad</th><th>Dato</th></tr>" +
									"<tr>" +
									"<td>Dyraste abodomang</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("hogst").getNavn() + "</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("hogst").getKategori() + "</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("hogst").getKostnad() + "kr</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("hogst").aarlegKostanad() + "kr</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("hogst").getDato() + "</td>" +
									"</tr>" +
									"<tr>" +
									"<td>Billeagaste abodomang</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("logst").getNavn() + "</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("logst").getKategori() + "</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("logst").getKostnad() + "kr</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("logst").aarlegKostanad() + "kr</td>" +
									"<td>" + register.getHogstEllerLogstAbodomang("logst").getDato() + "</td>" +
									"</tr>" +
									"</table></html>\n\n" +
									"Total kostnad per månad: " + register.getTotalMaanadsKostand() + "kr \n\n" +
									"Total kostand per år: " + register.getTotalAarKostand() + "kr";
						showMessageDialog(null,res);
					} else showMessageDialog(null, "Ingen abodomang funnet");
				} else showMessageDialog(null, "register eksisterer ikke");
				break;

				/**
				 * Registreringa av nye abodomang
				 */
				case HOVEDMENY_REG_ABODOMANG:
					if (register != null) {
						String navn = "";
						String kategori = "";
						boolean duplikatsjekk = false;

						/**
						 * Loop for å passa på at bruker ikkje sender inn duplikate abodomang
						 */
						do {
							navn = showInputDialog("Navn på abodomanget:");
							kategori = showInputDialog("kategori");

							if(register.getAlleIDuplikatSjekkSok(navn, kategori)){
								duplikatsjekk = true;
								showMessageDialog(null, "Abodomang med dette navnet finst allerede i samme kategori, abodomanget må ha eit anna navn.");
							}
							else{
								duplikatsjekk = false;
							}

						} while (duplikatsjekk);

						/**
						 * Videre inpug frå bruker og oppretting med tilbakemelding til bruker
						 */
						int kostnad = Integer.parseInt(showInputDialog("Kostand per månad:"));
						String dato = showInputDialog("Dato for start på abodomang:");

						Abodomang nyttAbodomang = new Abodomang(navn, kostnad, kategori, dato);
						boolean registrert = register.regNyAbodomang(nyttAbodomang);
						
						if (registrert) {
							showMessageDialog(null, "Nytt abodomang registrert");
						} else {
							showMessageDialog(null, "Registrering feilet");
						}
						
					} else {
						showMessageDialog(null, "Register eksisterer ikkje");
					}
				break;


				/**
				 * Søkemeny for alle søka
				 */				
				case HOVEDMENY_SOK:
					if (register != null) {
						int sokMenyValg = 0;
						String sokeStreng = "";
						String sokReturTekst = "";

						/**
						 * Loop for eigen søkemeny
						 */	
						while (sokMenyValg != SOK_AVSLUTT){
							sokMenyValg = showOptionDialog(null, "Søkemeny", "Velg kva type søk du vil gjere",  YES_NO_OPTION, INFORMATION_MESSAGE, null, sokMeyKnappAlternativ, sokMeyKnappAlternativ[0]);
							switch (sokMenyValg) {
								case SOK_KATEGORI:
									sokeStreng = showInputDialog("Skriv inn kategorien du vil søke etter:");
									sokReturTekst = "Søkeresultat for kategori: " + sokeStreng + "\n";
									break;
								case SOK_UNDER_X:
									sokeStreng = showInputDialog("Skriv inn kostnaden som du vil søke etter:");
									sokReturTekst = "Søkeresultat for kostnad under: " + sokeStreng + "kr \n";
									break;
								case SOK_OVER_X:
									sokeStreng = showInputDialog("Skriv inn kostnaden som du vil søke etter:");
									sokReturTekst = "Søkeresultat for kostnad over" + sokeStreng + "kr \n";
									break;
								case SOK_NAVN:
									sokeStreng = showInputDialog("Skriv inn abodomang navnet som du vil søke etter:");
									sokReturTekst = "Søkeresultat for abodomangnavn: " + sokeStreng + "\n";
									break;
								default:
									break;
							}

							/**
							 * Sjekk av brukerinput i søkestreng
							 */
							if (sokeStreng != null && !sokeStreng.trim().isEmpty()) {
								Abodomang[] resultat = register.getAlleISok(sokeStreng, sokMenyValg);
								if (resultat.length > 0) {
									
									sokReturTekst += "<html><table border='1' cellpadding='5'>" +
										"<tr><th>Navn</th><th>Kategori</th><th>Kostnad</th><th>Årleg kostand</th><th>Dato</th></tr>";
									
									for (int i = 0; i < resultat.length; i++) {
										sokReturTekst += "<tr>" +
											"<td>" + resultat[i].getNavn() + "</td>" +
											"<td>" + resultat[i].getKategori() + "</td>" +
											"<td>" + resultat[i].getKostnad() + "kr</td>" +
											"<td>" + resultat[i].aarlegKostanad() + "kr</td>" +
											"<td>" + resultat[i].getDato() + "</td>" +
											"</tr>";
									}
									sokReturTekst += "</table></html>";
									showMessageDialog(null, sokReturTekst);
								}
								else if (sokMenyValg == SOK_AVSLUTT){

								}	
								else {
									showMessageDialog(null, "Ingen søkeresultat funnet");
								}
							} else if (sokMenyValg == SOK_AVSLUTT){

							} else {
								showMessageDialog(null, "Ugyldig søkestreng");
							}
						}
						
					} else {
						showMessageDialog(null, "Register eksisterer ikke");
					}

				break;

				default: break;

			} // switch
		} // while
	} // main
} // class