/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

/**
 *
 * @author Thibaut
 */

    interface Veh_a_moteur

{

            int PUISSFISCALE = 1;                   // Par défaut, c’est static et final

            int PUISSREELLE = 2;                    // Par défaut, c’est static et final

            public int rendPuissance(int i);           // Par défaut, c’est abstract

            public float rendConso();                   // Par défaut, c’est abstract

}

