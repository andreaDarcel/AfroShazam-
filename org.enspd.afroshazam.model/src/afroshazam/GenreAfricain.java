/**
 */
package afroshazam;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Genre Africain</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see afroshazam.AfroshazamPackage#getGenreAfricain()
 * @model
 * @generated
 */
public enum GenreAfricain implements Enumerator {
	/**
	 * The '<em><b>BIKUTSI</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BIKUTSI_VALUE
	 * @generated
	 * @ordered
	 */
	BIKUTSI(0, "BIKUTSI", "BIKUTSI"),

	/**
	 * The '<em><b>MAKOSSA</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MAKOSSA_VALUE
	 * @generated
	 * @ordered
	 */
	MAKOSSA(1, "MAKOSSA", "MAKOSSA"),

	/**
	 * The '<em><b>AFROBEATS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AFROBEATS_VALUE
	 * @generated
	 * @ordered
	 */
	AFROBEATS(2, "AFROBEATS", "AFROBEATS"),

	/**
	 * The '<em><b>AMAPIANO</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AMAPIANO_VALUE
	 * @generated
	 * @ordered
	 */
	AMAPIANO(3, "AMAPIANO", "AMAPIANO"),

	/**
	 * The '<em><b>NDOMBOLO</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NDOMBOLO_VALUE
	 * @generated
	 * @ordered
	 */
	NDOMBOLO(4, "NDOMBOLO", "NDOMBOLO"),

	/**
	 * The '<em><b>COUPE DECALE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #COUPE_DECALE_VALUE
	 * @generated
	 * @ordered
	 */
	COUPE_DECALE(5, "COUPE_DECALE", "COUPE_DECALE");

	/**
	 * The '<em><b>BIKUTSI</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BIKUTSI
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int BIKUTSI_VALUE = 0;

	/**
	 * The '<em><b>MAKOSSA</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MAKOSSA
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int MAKOSSA_VALUE = 1;

	/**
	 * The '<em><b>AFROBEATS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AFROBEATS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int AFROBEATS_VALUE = 2;

	/**
	 * The '<em><b>AMAPIANO</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AMAPIANO
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int AMAPIANO_VALUE = 3;

	/**
	 * The '<em><b>NDOMBOLO</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NDOMBOLO
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NDOMBOLO_VALUE = 4;

	/**
	 * The '<em><b>COUPE DECALE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #COUPE_DECALE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int COUPE_DECALE_VALUE = 5;

	/**
	 * An array of all the '<em><b>Genre Africain</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final GenreAfricain[] VALUES_ARRAY =
		new GenreAfricain[] {
			BIKUTSI,
			MAKOSSA,
			AFROBEATS,
			AMAPIANO,
			NDOMBOLO,
			COUPE_DECALE,
		};

	/**
	 * A public read-only list of all the '<em><b>Genre Africain</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<GenreAfricain> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Genre Africain</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static GenreAfricain get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			GenreAfricain result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Genre Africain</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static GenreAfricain getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			GenreAfricain result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Genre Africain</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static GenreAfricain get(int value) {
		switch (value) {
			case BIKUTSI_VALUE: return BIKUTSI;
			case MAKOSSA_VALUE: return MAKOSSA;
			case AFROBEATS_VALUE: return AFROBEATS;
			case AMAPIANO_VALUE: return AMAPIANO;
			case NDOMBOLO_VALUE: return NDOMBOLO;
			case COUPE_DECALE_VALUE: return COUPE_DECALE;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private GenreAfricain(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
	  return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //GenreAfricain
