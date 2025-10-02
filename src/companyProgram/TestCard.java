package companyProgram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

enum Suit {
	Clubs, Diamonds, Hearts, Spades;

}

enum CardRank {
	ACE, KING, QUEEN, JACK, TEN, NINE, EIGHT, SEVEN, SIX, FIVE, FOUR, THREE, TWO;
	// K(13), Q(12), J(11), TEN(10), NINE(9), EIGHT(8), SEVEN(7), SIX(6), FIVE(5),
	// FOUR(4), THREE(3), TWO(2), A(14);

//	private int rank;
//
//	CardRank() {
//		this.rank = rank;
//	}
//
//	public int getValue() {
//		return this.rank;
//	}
}

class Card implements Comparable<Card> {

	private Suit suit;
	private CardRank rank;

	Card(CardRank rank, Suit suit) {
		this.rank = rank;
		this.suit = suit;
	}

	public Suit getSuit() {
		return suit;
	}

	public void setSuit(Suit suit) {
		this.suit = suit;
	}

	public CardRank getRank() {
		return rank;
	}

	public void setRank(CardRank rank) {
		this.rank = rank;
	}

	@Override
	public String toString() {
		return "Card [suit=" + suit + ", rank=" + rank + "]";
	}

	@Override
	public int compareTo(Card o) {
		int value = o.suit.compareTo(this.suit);
		if (value == 0) {
			return -o.rank.compareTo(this.rank); 
		} else {
			return value;
		}
	}

}

public class TestCard {

	public static void main(String[] args) {

		List<Card> list = new ArrayList<Card>();
		for (Suit suit : Suit.values()) {
			for (CardRank rank : CardRank.values()) {
				list.add(new Card(rank, suit));
			}
		}
		Collections.shuffle(list);
		System.out.println();
		//System.out.println(list);
		Collections.sort(list);
//		list = list.stream().sorted((c1, c2) -> c1.getRank().getValue() > c2.getRank().getValue() ? 1
//				: ((c1.getRank().getValue() < c2.getRank().getValue()) ? -1 : 0)).collect(Collectors.toList());
		System.out.println(list);
		
		

	}

}
