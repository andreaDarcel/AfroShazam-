/**
 */
package afroshazam.metamodel.Relationnel;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Column</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.metamodel.Relationnel.Column#getName <em>Name</em>}</li>
 *   <li>{@link afroshazam.metamodel.Relationnel.Column#getSqlType <em>Sql Type</em>}</li>
 *   <li>{@link afroshazam.metamodel.Relationnel.Column#isIsPrimaryKey <em>Is Primary Key</em>}</li>
 * </ul>
 *
 * @see afroshazam.metamodel.Relationnel.RelationnelPackage#getColumn()
 * @model
 * @generated
 */
public interface Column extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see afroshazam.metamodel.Relationnel.RelationnelPackage#getColumn_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link afroshazam.metamodel.Relationnel.Column#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Sql Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sql Type</em>' attribute.
	 * @see #setSqlType(String)
	 * @see afroshazam.metamodel.Relationnel.RelationnelPackage#getColumn_SqlType()
	 * @model
	 * @generated
	 */
	String getSqlType();

	/**
	 * Sets the value of the '{@link afroshazam.metamodel.Relationnel.Column#getSqlType <em>Sql Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Sql Type</em>' attribute.
	 * @see #getSqlType()
	 * @generated
	 */
	void setSqlType(String value);

	/**
	 * Returns the value of the '<em><b>Is Primary Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Is Primary Key</em>' attribute.
	 * @see #setIsPrimaryKey(boolean)
	 * @see afroshazam.metamodel.Relationnel.RelationnelPackage#getColumn_IsPrimaryKey()
	 * @model
	 * @generated
	 */
	boolean isIsPrimaryKey();

	/**
	 * Sets the value of the '{@link afroshazam.metamodel.Relationnel.Column#isIsPrimaryKey <em>Is Primary Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is Primary Key</em>' attribute.
	 * @see #isIsPrimaryKey()
	 * @generated
	 */
	void setIsPrimaryKey(boolean value);

} // Column
