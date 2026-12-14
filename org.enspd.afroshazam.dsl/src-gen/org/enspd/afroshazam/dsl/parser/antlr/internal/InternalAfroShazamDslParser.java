package org.enspd.afroshazam.dsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.enspd.afroshazam.dsl.services.AfroShazamDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalAfroShazamDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_INT", "RULE_SCORE", "RULE_ID", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'plateforme'", "'{'", "'}'", "'artiste'", "'pays'", "'morceau'", "'genre'", "'duree'", "'empreinte'", "'par'", "','", "'parole'", "'['", "'@'", "'s]'", "'session'", "'extrait'", "'score'", "'match'", "'BIKUTSI'", "'MAKOSSA'", "'AFROBEATS'", "'AMAPIANO'", "'NDOMBOLO'", "'COUPE_DECALE'"
    };
    public static final int RULE_STRING=4;
    public static final int RULE_SL_COMMENT=9;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__33=33;
    public static final int T__12=12;
    public static final int T__34=34;
    public static final int T__13=13;
    public static final int T__35=35;
    public static final int T__14=14;
    public static final int T__36=36;
    public static final int RULE_SCORE=6;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_ID=7;
    public static final int RULE_WS=10;
    public static final int RULE_ANY_OTHER=11;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=8;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalAfroShazamDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalAfroShazamDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalAfroShazamDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalAfroShazamDsl.g"; }



     	private AfroShazamDslGrammarAccess grammarAccess;

        public InternalAfroShazamDslParser(TokenStream input, AfroShazamDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Plateforme";
       	}

       	@Override
       	protected AfroShazamDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRulePlateforme"
    // InternalAfroShazamDsl.g:65:1: entryRulePlateforme returns [EObject current=null] : iv_rulePlateforme= rulePlateforme EOF ;
    public final EObject entryRulePlateforme() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePlateforme = null;


        try {
            // InternalAfroShazamDsl.g:65:51: (iv_rulePlateforme= rulePlateforme EOF )
            // InternalAfroShazamDsl.g:66:2: iv_rulePlateforme= rulePlateforme EOF
            {
             newCompositeNode(grammarAccess.getPlateformeRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePlateforme=rulePlateforme();

            state._fsp--;

             current =iv_rulePlateforme; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePlateforme"


    // $ANTLR start "rulePlateforme"
    // InternalAfroShazamDsl.g:72:1: rulePlateforme returns [EObject current=null] : ( () otherlv_1= 'plateforme' otherlv_2= '{' ( (lv_artistes_3_0= ruleArtiste ) )* ( (lv_morceaux_4_0= ruleMorceau ) )* ( (lv_sessions_5_0= ruleSessionReconnaissance ) )* otherlv_6= '}' ) ;
    public final EObject rulePlateforme() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_6=null;
        EObject lv_artistes_3_0 = null;

        EObject lv_morceaux_4_0 = null;

        EObject lv_sessions_5_0 = null;



        	enterRule();

        try {
            // InternalAfroShazamDsl.g:78:2: ( ( () otherlv_1= 'plateforme' otherlv_2= '{' ( (lv_artistes_3_0= ruleArtiste ) )* ( (lv_morceaux_4_0= ruleMorceau ) )* ( (lv_sessions_5_0= ruleSessionReconnaissance ) )* otherlv_6= '}' ) )
            // InternalAfroShazamDsl.g:79:2: ( () otherlv_1= 'plateforme' otherlv_2= '{' ( (lv_artistes_3_0= ruleArtiste ) )* ( (lv_morceaux_4_0= ruleMorceau ) )* ( (lv_sessions_5_0= ruleSessionReconnaissance ) )* otherlv_6= '}' )
            {
            // InternalAfroShazamDsl.g:79:2: ( () otherlv_1= 'plateforme' otherlv_2= '{' ( (lv_artistes_3_0= ruleArtiste ) )* ( (lv_morceaux_4_0= ruleMorceau ) )* ( (lv_sessions_5_0= ruleSessionReconnaissance ) )* otherlv_6= '}' )
            // InternalAfroShazamDsl.g:80:3: () otherlv_1= 'plateforme' otherlv_2= '{' ( (lv_artistes_3_0= ruleArtiste ) )* ( (lv_morceaux_4_0= ruleMorceau ) )* ( (lv_sessions_5_0= ruleSessionReconnaissance ) )* otherlv_6= '}'
            {
            // InternalAfroShazamDsl.g:80:3: ()
            // InternalAfroShazamDsl.g:81:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getPlateformeAccess().getPlateformeAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,12,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getPlateformeAccess().getPlateformeKeyword_1());
            		
            otherlv_2=(Token)match(input,13,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getPlateformeAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalAfroShazamDsl.g:95:3: ( (lv_artistes_3_0= ruleArtiste ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==15) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:96:4: (lv_artistes_3_0= ruleArtiste )
            	    {
            	    // InternalAfroShazamDsl.g:96:4: (lv_artistes_3_0= ruleArtiste )
            	    // InternalAfroShazamDsl.g:97:5: lv_artistes_3_0= ruleArtiste
            	    {

            	    					newCompositeNode(grammarAccess.getPlateformeAccess().getArtistesArtisteParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_4);
            	    lv_artistes_3_0=ruleArtiste();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getPlateformeRule());
            	    					}
            	    					add(
            	    						current,
            	    						"artistes",
            	    						lv_artistes_3_0,
            	    						"org.enspd.afroshazam.dsl.AfroShazamDsl.Artiste");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            // InternalAfroShazamDsl.g:114:3: ( (lv_morceaux_4_0= ruleMorceau ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==17) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:115:4: (lv_morceaux_4_0= ruleMorceau )
            	    {
            	    // InternalAfroShazamDsl.g:115:4: (lv_morceaux_4_0= ruleMorceau )
            	    // InternalAfroShazamDsl.g:116:5: lv_morceaux_4_0= ruleMorceau
            	    {

            	    					newCompositeNode(grammarAccess.getPlateformeAccess().getMorceauxMorceauParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_5);
            	    lv_morceaux_4_0=ruleMorceau();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getPlateformeRule());
            	    					}
            	    					add(
            	    						current,
            	    						"morceaux",
            	    						lv_morceaux_4_0,
            	    						"org.enspd.afroshazam.dsl.AfroShazamDsl.Morceau");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            // InternalAfroShazamDsl.g:133:3: ( (lv_sessions_5_0= ruleSessionReconnaissance ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==27) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:134:4: (lv_sessions_5_0= ruleSessionReconnaissance )
            	    {
            	    // InternalAfroShazamDsl.g:134:4: (lv_sessions_5_0= ruleSessionReconnaissance )
            	    // InternalAfroShazamDsl.g:135:5: lv_sessions_5_0= ruleSessionReconnaissance
            	    {

            	    					newCompositeNode(grammarAccess.getPlateformeAccess().getSessionsSessionReconnaissanceParserRuleCall_5_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_sessions_5_0=ruleSessionReconnaissance();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getPlateformeRule());
            	    					}
            	    					add(
            	    						current,
            	    						"sessions",
            	    						lv_sessions_5_0,
            	    						"org.enspd.afroshazam.dsl.AfroShazamDsl.SessionReconnaissance");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            otherlv_6=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getPlateformeAccess().getRightCurlyBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePlateforme"


    // $ANTLR start "entryRuleArtiste"
    // InternalAfroShazamDsl.g:160:1: entryRuleArtiste returns [EObject current=null] : iv_ruleArtiste= ruleArtiste EOF ;
    public final EObject entryRuleArtiste() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleArtiste = null;


        try {
            // InternalAfroShazamDsl.g:160:48: (iv_ruleArtiste= ruleArtiste EOF )
            // InternalAfroShazamDsl.g:161:2: iv_ruleArtiste= ruleArtiste EOF
            {
             newCompositeNode(grammarAccess.getArtisteRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleArtiste=ruleArtiste();

            state._fsp--;

             current =iv_ruleArtiste; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleArtiste"


    // $ANTLR start "ruleArtiste"
    // InternalAfroShazamDsl.g:167:1: ruleArtiste returns [EObject current=null] : (otherlv_0= 'artiste' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= 'pays' ( (lv_paysOrigine_3_0= RULE_STRING ) ) ) ;
    public final EObject ruleArtiste() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Token otherlv_2=null;
        Token lv_paysOrigine_3_0=null;


        	enterRule();

        try {
            // InternalAfroShazamDsl.g:173:2: ( (otherlv_0= 'artiste' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= 'pays' ( (lv_paysOrigine_3_0= RULE_STRING ) ) ) )
            // InternalAfroShazamDsl.g:174:2: (otherlv_0= 'artiste' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= 'pays' ( (lv_paysOrigine_3_0= RULE_STRING ) ) )
            {
            // InternalAfroShazamDsl.g:174:2: (otherlv_0= 'artiste' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= 'pays' ( (lv_paysOrigine_3_0= RULE_STRING ) ) )
            // InternalAfroShazamDsl.g:175:3: otherlv_0= 'artiste' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= 'pays' ( (lv_paysOrigine_3_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,15,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getArtisteAccess().getArtisteKeyword_0());
            		
            // InternalAfroShazamDsl.g:179:3: ( (lv_nom_1_0= RULE_STRING ) )
            // InternalAfroShazamDsl.g:180:4: (lv_nom_1_0= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:180:4: (lv_nom_1_0= RULE_STRING )
            // InternalAfroShazamDsl.g:181:5: lv_nom_1_0= RULE_STRING
            {
            lv_nom_1_0=(Token)match(input,RULE_STRING,FOLLOW_8); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getArtisteAccess().getNomSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getArtisteRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,16,FOLLOW_7); 

            			newLeafNode(otherlv_2, grammarAccess.getArtisteAccess().getPaysKeyword_2());
            		
            // InternalAfroShazamDsl.g:201:3: ( (lv_paysOrigine_3_0= RULE_STRING ) )
            // InternalAfroShazamDsl.g:202:4: (lv_paysOrigine_3_0= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:202:4: (lv_paysOrigine_3_0= RULE_STRING )
            // InternalAfroShazamDsl.g:203:5: lv_paysOrigine_3_0= RULE_STRING
            {
            lv_paysOrigine_3_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_paysOrigine_3_0, grammarAccess.getArtisteAccess().getPaysOrigineSTRINGTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getArtisteRule());
            					}
            					setWithLastConsumed(
            						current,
            						"paysOrigine",
            						lv_paysOrigine_3_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleArtiste"


    // $ANTLR start "entryRuleMorceau"
    // InternalAfroShazamDsl.g:223:1: entryRuleMorceau returns [EObject current=null] : iv_ruleMorceau= ruleMorceau EOF ;
    public final EObject entryRuleMorceau() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMorceau = null;


        try {
            // InternalAfroShazamDsl.g:223:48: (iv_ruleMorceau= ruleMorceau EOF )
            // InternalAfroShazamDsl.g:224:2: iv_ruleMorceau= ruleMorceau EOF
            {
             newCompositeNode(grammarAccess.getMorceauRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMorceau=ruleMorceau();

            state._fsp--;

             current =iv_ruleMorceau; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMorceau"


    // $ANTLR start "ruleMorceau"
    // InternalAfroShazamDsl.g:230:1: ruleMorceau returns [EObject current=null] : (otherlv_0= 'morceau' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'genre' ( (lv_genre_3_0= ruleGenreAfricain ) ) otherlv_4= 'duree' ( (lv_dureeSecondes_5_0= RULE_INT ) ) otherlv_6= 'empreinte' ( (lv_empreinteAudio_7_0= RULE_STRING ) ) otherlv_8= 'par' ( (otherlv_9= RULE_STRING ) ) (otherlv_10= ',' ( (otherlv_11= RULE_STRING ) ) )* otherlv_12= '{' ( (lv_paroles_13_0= ruleParole ) )* otherlv_14= '}' ) ;
    public final EObject ruleMorceau() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_titre_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token lv_dureeSecondes_5_0=null;
        Token otherlv_6=null;
        Token lv_empreinteAudio_7_0=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token otherlv_14=null;
        Enumerator lv_genre_3_0 = null;

        EObject lv_paroles_13_0 = null;



        	enterRule();

        try {
            // InternalAfroShazamDsl.g:236:2: ( (otherlv_0= 'morceau' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'genre' ( (lv_genre_3_0= ruleGenreAfricain ) ) otherlv_4= 'duree' ( (lv_dureeSecondes_5_0= RULE_INT ) ) otherlv_6= 'empreinte' ( (lv_empreinteAudio_7_0= RULE_STRING ) ) otherlv_8= 'par' ( (otherlv_9= RULE_STRING ) ) (otherlv_10= ',' ( (otherlv_11= RULE_STRING ) ) )* otherlv_12= '{' ( (lv_paroles_13_0= ruleParole ) )* otherlv_14= '}' ) )
            // InternalAfroShazamDsl.g:237:2: (otherlv_0= 'morceau' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'genre' ( (lv_genre_3_0= ruleGenreAfricain ) ) otherlv_4= 'duree' ( (lv_dureeSecondes_5_0= RULE_INT ) ) otherlv_6= 'empreinte' ( (lv_empreinteAudio_7_0= RULE_STRING ) ) otherlv_8= 'par' ( (otherlv_9= RULE_STRING ) ) (otherlv_10= ',' ( (otherlv_11= RULE_STRING ) ) )* otherlv_12= '{' ( (lv_paroles_13_0= ruleParole ) )* otherlv_14= '}' )
            {
            // InternalAfroShazamDsl.g:237:2: (otherlv_0= 'morceau' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'genre' ( (lv_genre_3_0= ruleGenreAfricain ) ) otherlv_4= 'duree' ( (lv_dureeSecondes_5_0= RULE_INT ) ) otherlv_6= 'empreinte' ( (lv_empreinteAudio_7_0= RULE_STRING ) ) otherlv_8= 'par' ( (otherlv_9= RULE_STRING ) ) (otherlv_10= ',' ( (otherlv_11= RULE_STRING ) ) )* otherlv_12= '{' ( (lv_paroles_13_0= ruleParole ) )* otherlv_14= '}' )
            // InternalAfroShazamDsl.g:238:3: otherlv_0= 'morceau' ( (lv_titre_1_0= RULE_STRING ) ) otherlv_2= 'genre' ( (lv_genre_3_0= ruleGenreAfricain ) ) otherlv_4= 'duree' ( (lv_dureeSecondes_5_0= RULE_INT ) ) otherlv_6= 'empreinte' ( (lv_empreinteAudio_7_0= RULE_STRING ) ) otherlv_8= 'par' ( (otherlv_9= RULE_STRING ) ) (otherlv_10= ',' ( (otherlv_11= RULE_STRING ) ) )* otherlv_12= '{' ( (lv_paroles_13_0= ruleParole ) )* otherlv_14= '}'
            {
            otherlv_0=(Token)match(input,17,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getMorceauAccess().getMorceauKeyword_0());
            		
            // InternalAfroShazamDsl.g:242:3: ( (lv_titre_1_0= RULE_STRING ) )
            // InternalAfroShazamDsl.g:243:4: (lv_titre_1_0= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:243:4: (lv_titre_1_0= RULE_STRING )
            // InternalAfroShazamDsl.g:244:5: lv_titre_1_0= RULE_STRING
            {
            lv_titre_1_0=(Token)match(input,RULE_STRING,FOLLOW_9); 

            					newLeafNode(lv_titre_1_0, grammarAccess.getMorceauAccess().getTitreSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMorceauRule());
            					}
            					setWithLastConsumed(
            						current,
            						"titre",
            						lv_titre_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,18,FOLLOW_10); 

            			newLeafNode(otherlv_2, grammarAccess.getMorceauAccess().getGenreKeyword_2());
            		
            // InternalAfroShazamDsl.g:264:3: ( (lv_genre_3_0= ruleGenreAfricain ) )
            // InternalAfroShazamDsl.g:265:4: (lv_genre_3_0= ruleGenreAfricain )
            {
            // InternalAfroShazamDsl.g:265:4: (lv_genre_3_0= ruleGenreAfricain )
            // InternalAfroShazamDsl.g:266:5: lv_genre_3_0= ruleGenreAfricain
            {

            					newCompositeNode(grammarAccess.getMorceauAccess().getGenreGenreAfricainEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_11);
            lv_genre_3_0=ruleGenreAfricain();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getMorceauRule());
            					}
            					set(
            						current,
            						"genre",
            						lv_genre_3_0,
            						"org.enspd.afroshazam.dsl.AfroShazamDsl.GenreAfricain");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,19,FOLLOW_12); 

            			newLeafNode(otherlv_4, grammarAccess.getMorceauAccess().getDureeKeyword_4());
            		
            // InternalAfroShazamDsl.g:287:3: ( (lv_dureeSecondes_5_0= RULE_INT ) )
            // InternalAfroShazamDsl.g:288:4: (lv_dureeSecondes_5_0= RULE_INT )
            {
            // InternalAfroShazamDsl.g:288:4: (lv_dureeSecondes_5_0= RULE_INT )
            // InternalAfroShazamDsl.g:289:5: lv_dureeSecondes_5_0= RULE_INT
            {
            lv_dureeSecondes_5_0=(Token)match(input,RULE_INT,FOLLOW_13); 

            					newLeafNode(lv_dureeSecondes_5_0, grammarAccess.getMorceauAccess().getDureeSecondesINTTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMorceauRule());
            					}
            					setWithLastConsumed(
            						current,
            						"dureeSecondes",
            						lv_dureeSecondes_5_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_6=(Token)match(input,20,FOLLOW_7); 

            			newLeafNode(otherlv_6, grammarAccess.getMorceauAccess().getEmpreinteKeyword_6());
            		
            // InternalAfroShazamDsl.g:309:3: ( (lv_empreinteAudio_7_0= RULE_STRING ) )
            // InternalAfroShazamDsl.g:310:4: (lv_empreinteAudio_7_0= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:310:4: (lv_empreinteAudio_7_0= RULE_STRING )
            // InternalAfroShazamDsl.g:311:5: lv_empreinteAudio_7_0= RULE_STRING
            {
            lv_empreinteAudio_7_0=(Token)match(input,RULE_STRING,FOLLOW_14); 

            					newLeafNode(lv_empreinteAudio_7_0, grammarAccess.getMorceauAccess().getEmpreinteAudioSTRINGTerminalRuleCall_7_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMorceauRule());
            					}
            					setWithLastConsumed(
            						current,
            						"empreinteAudio",
            						lv_empreinteAudio_7_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_8=(Token)match(input,21,FOLLOW_7); 

            			newLeafNode(otherlv_8, grammarAccess.getMorceauAccess().getParKeyword_8());
            		
            // InternalAfroShazamDsl.g:331:3: ( (otherlv_9= RULE_STRING ) )
            // InternalAfroShazamDsl.g:332:4: (otherlv_9= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:332:4: (otherlv_9= RULE_STRING )
            // InternalAfroShazamDsl.g:333:5: otherlv_9= RULE_STRING
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMorceauRule());
            					}
            				
            otherlv_9=(Token)match(input,RULE_STRING,FOLLOW_15); 

            					newLeafNode(otherlv_9, grammarAccess.getMorceauAccess().getInterpretesArtisteCrossReference_9_0());
            				

            }


            }

            // InternalAfroShazamDsl.g:344:3: (otherlv_10= ',' ( (otherlv_11= RULE_STRING ) ) )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==22) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:345:4: otherlv_10= ',' ( (otherlv_11= RULE_STRING ) )
            	    {
            	    otherlv_10=(Token)match(input,22,FOLLOW_7); 

            	    				newLeafNode(otherlv_10, grammarAccess.getMorceauAccess().getCommaKeyword_10_0());
            	    			
            	    // InternalAfroShazamDsl.g:349:4: ( (otherlv_11= RULE_STRING ) )
            	    // InternalAfroShazamDsl.g:350:5: (otherlv_11= RULE_STRING )
            	    {
            	    // InternalAfroShazamDsl.g:350:5: (otherlv_11= RULE_STRING )
            	    // InternalAfroShazamDsl.g:351:6: otherlv_11= RULE_STRING
            	    {

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getMorceauRule());
            	    						}
            	    					
            	    otherlv_11=(Token)match(input,RULE_STRING,FOLLOW_15); 

            	    						newLeafNode(otherlv_11, grammarAccess.getMorceauAccess().getInterpretesArtisteCrossReference_10_1_0());
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

            otherlv_12=(Token)match(input,13,FOLLOW_16); 

            			newLeafNode(otherlv_12, grammarAccess.getMorceauAccess().getLeftCurlyBracketKeyword_11());
            		
            // InternalAfroShazamDsl.g:367:3: ( (lv_paroles_13_0= ruleParole ) )*
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==23) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:368:4: (lv_paroles_13_0= ruleParole )
            	    {
            	    // InternalAfroShazamDsl.g:368:4: (lv_paroles_13_0= ruleParole )
            	    // InternalAfroShazamDsl.g:369:5: lv_paroles_13_0= ruleParole
            	    {

            	    					newCompositeNode(grammarAccess.getMorceauAccess().getParolesParoleParserRuleCall_12_0());
            	    				
            	    pushFollow(FOLLOW_16);
            	    lv_paroles_13_0=ruleParole();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getMorceauRule());
            	    					}
            	    					add(
            	    						current,
            	    						"paroles",
            	    						lv_paroles_13_0,
            	    						"org.enspd.afroshazam.dsl.AfroShazamDsl.Parole");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop5;
                }
            } while (true);

            otherlv_14=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_14, grammarAccess.getMorceauAccess().getRightCurlyBracketKeyword_13());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMorceau"


    // $ANTLR start "entryRuleParole"
    // InternalAfroShazamDsl.g:394:1: entryRuleParole returns [EObject current=null] : iv_ruleParole= ruleParole EOF ;
    public final EObject entryRuleParole() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleParole = null;


        try {
            // InternalAfroShazamDsl.g:394:47: (iv_ruleParole= ruleParole EOF )
            // InternalAfroShazamDsl.g:395:2: iv_ruleParole= ruleParole EOF
            {
             newCompositeNode(grammarAccess.getParoleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleParole=ruleParole();

            state._fsp--;

             current =iv_ruleParole; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleParole"


    // $ANTLR start "ruleParole"
    // InternalAfroShazamDsl.g:401:1: ruleParole returns [EObject current=null] : (otherlv_0= 'parole' otherlv_1= '[' ( (lv_langue_2_0= RULE_STRING ) ) otherlv_3= '@' ( (lv_secondeDebut_4_0= RULE_INT ) ) otherlv_5= 's]' ( (lv_texte_6_0= RULE_STRING ) ) ) ;
    public final EObject ruleParole() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_langue_2_0=null;
        Token otherlv_3=null;
        Token lv_secondeDebut_4_0=null;
        Token otherlv_5=null;
        Token lv_texte_6_0=null;


        	enterRule();

        try {
            // InternalAfroShazamDsl.g:407:2: ( (otherlv_0= 'parole' otherlv_1= '[' ( (lv_langue_2_0= RULE_STRING ) ) otherlv_3= '@' ( (lv_secondeDebut_4_0= RULE_INT ) ) otherlv_5= 's]' ( (lv_texte_6_0= RULE_STRING ) ) ) )
            // InternalAfroShazamDsl.g:408:2: (otherlv_0= 'parole' otherlv_1= '[' ( (lv_langue_2_0= RULE_STRING ) ) otherlv_3= '@' ( (lv_secondeDebut_4_0= RULE_INT ) ) otherlv_5= 's]' ( (lv_texte_6_0= RULE_STRING ) ) )
            {
            // InternalAfroShazamDsl.g:408:2: (otherlv_0= 'parole' otherlv_1= '[' ( (lv_langue_2_0= RULE_STRING ) ) otherlv_3= '@' ( (lv_secondeDebut_4_0= RULE_INT ) ) otherlv_5= 's]' ( (lv_texte_6_0= RULE_STRING ) ) )
            // InternalAfroShazamDsl.g:409:3: otherlv_0= 'parole' otherlv_1= '[' ( (lv_langue_2_0= RULE_STRING ) ) otherlv_3= '@' ( (lv_secondeDebut_4_0= RULE_INT ) ) otherlv_5= 's]' ( (lv_texte_6_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,23,FOLLOW_17); 

            			newLeafNode(otherlv_0, grammarAccess.getParoleAccess().getParoleKeyword_0());
            		
            otherlv_1=(Token)match(input,24,FOLLOW_7); 

            			newLeafNode(otherlv_1, grammarAccess.getParoleAccess().getLeftSquareBracketKeyword_1());
            		
            // InternalAfroShazamDsl.g:417:3: ( (lv_langue_2_0= RULE_STRING ) )
            // InternalAfroShazamDsl.g:418:4: (lv_langue_2_0= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:418:4: (lv_langue_2_0= RULE_STRING )
            // InternalAfroShazamDsl.g:419:5: lv_langue_2_0= RULE_STRING
            {
            lv_langue_2_0=(Token)match(input,RULE_STRING,FOLLOW_18); 

            					newLeafNode(lv_langue_2_0, grammarAccess.getParoleAccess().getLangueSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getParoleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"langue",
            						lv_langue_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,25,FOLLOW_12); 

            			newLeafNode(otherlv_3, grammarAccess.getParoleAccess().getCommercialAtKeyword_3());
            		
            // InternalAfroShazamDsl.g:439:3: ( (lv_secondeDebut_4_0= RULE_INT ) )
            // InternalAfroShazamDsl.g:440:4: (lv_secondeDebut_4_0= RULE_INT )
            {
            // InternalAfroShazamDsl.g:440:4: (lv_secondeDebut_4_0= RULE_INT )
            // InternalAfroShazamDsl.g:441:5: lv_secondeDebut_4_0= RULE_INT
            {
            lv_secondeDebut_4_0=(Token)match(input,RULE_INT,FOLLOW_19); 

            					newLeafNode(lv_secondeDebut_4_0, grammarAccess.getParoleAccess().getSecondeDebutINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getParoleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"secondeDebut",
            						lv_secondeDebut_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,26,FOLLOW_7); 

            			newLeafNode(otherlv_5, grammarAccess.getParoleAccess().getSKeyword_5());
            		
            // InternalAfroShazamDsl.g:461:3: ( (lv_texte_6_0= RULE_STRING ) )
            // InternalAfroShazamDsl.g:462:4: (lv_texte_6_0= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:462:4: (lv_texte_6_0= RULE_STRING )
            // InternalAfroShazamDsl.g:463:5: lv_texte_6_0= RULE_STRING
            {
            lv_texte_6_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_texte_6_0, grammarAccess.getParoleAccess().getTexteSTRINGTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getParoleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"texte",
            						lv_texte_6_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleParole"


    // $ANTLR start "entryRuleSessionReconnaissance"
    // InternalAfroShazamDsl.g:483:1: entryRuleSessionReconnaissance returns [EObject current=null] : iv_ruleSessionReconnaissance= ruleSessionReconnaissance EOF ;
    public final EObject entryRuleSessionReconnaissance() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSessionReconnaissance = null;


        try {
            // InternalAfroShazamDsl.g:483:62: (iv_ruleSessionReconnaissance= ruleSessionReconnaissance EOF )
            // InternalAfroShazamDsl.g:484:2: iv_ruleSessionReconnaissance= ruleSessionReconnaissance EOF
            {
             newCompositeNode(grammarAccess.getSessionReconnaissanceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSessionReconnaissance=ruleSessionReconnaissance();

            state._fsp--;

             current =iv_ruleSessionReconnaissance; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSessionReconnaissance"


    // $ANTLR start "ruleSessionReconnaissance"
    // InternalAfroShazamDsl.g:490:1: ruleSessionReconnaissance returns [EObject current=null] : (otherlv_0= 'session' otherlv_1= 'extrait' ( (lv_extraitAudio_2_0= RULE_STRING ) ) otherlv_3= 'score' ( (lv_scoreConfiance_4_0= RULE_SCORE ) ) otherlv_5= 'match' ( (otherlv_6= RULE_STRING ) ) ) ;
    public final EObject ruleSessionReconnaissance() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_extraitAudio_2_0=null;
        Token otherlv_3=null;
        Token lv_scoreConfiance_4_0=null;
        Token otherlv_5=null;
        Token otherlv_6=null;


        	enterRule();

        try {
            // InternalAfroShazamDsl.g:496:2: ( (otherlv_0= 'session' otherlv_1= 'extrait' ( (lv_extraitAudio_2_0= RULE_STRING ) ) otherlv_3= 'score' ( (lv_scoreConfiance_4_0= RULE_SCORE ) ) otherlv_5= 'match' ( (otherlv_6= RULE_STRING ) ) ) )
            // InternalAfroShazamDsl.g:497:2: (otherlv_0= 'session' otherlv_1= 'extrait' ( (lv_extraitAudio_2_0= RULE_STRING ) ) otherlv_3= 'score' ( (lv_scoreConfiance_4_0= RULE_SCORE ) ) otherlv_5= 'match' ( (otherlv_6= RULE_STRING ) ) )
            {
            // InternalAfroShazamDsl.g:497:2: (otherlv_0= 'session' otherlv_1= 'extrait' ( (lv_extraitAudio_2_0= RULE_STRING ) ) otherlv_3= 'score' ( (lv_scoreConfiance_4_0= RULE_SCORE ) ) otherlv_5= 'match' ( (otherlv_6= RULE_STRING ) ) )
            // InternalAfroShazamDsl.g:498:3: otherlv_0= 'session' otherlv_1= 'extrait' ( (lv_extraitAudio_2_0= RULE_STRING ) ) otherlv_3= 'score' ( (lv_scoreConfiance_4_0= RULE_SCORE ) ) otherlv_5= 'match' ( (otherlv_6= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,27,FOLLOW_20); 

            			newLeafNode(otherlv_0, grammarAccess.getSessionReconnaissanceAccess().getSessionKeyword_0());
            		
            otherlv_1=(Token)match(input,28,FOLLOW_7); 

            			newLeafNode(otherlv_1, grammarAccess.getSessionReconnaissanceAccess().getExtraitKeyword_1());
            		
            // InternalAfroShazamDsl.g:506:3: ( (lv_extraitAudio_2_0= RULE_STRING ) )
            // InternalAfroShazamDsl.g:507:4: (lv_extraitAudio_2_0= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:507:4: (lv_extraitAudio_2_0= RULE_STRING )
            // InternalAfroShazamDsl.g:508:5: lv_extraitAudio_2_0= RULE_STRING
            {
            lv_extraitAudio_2_0=(Token)match(input,RULE_STRING,FOLLOW_21); 

            					newLeafNode(lv_extraitAudio_2_0, grammarAccess.getSessionReconnaissanceAccess().getExtraitAudioSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSessionReconnaissanceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"extraitAudio",
            						lv_extraitAudio_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,29,FOLLOW_22); 

            			newLeafNode(otherlv_3, grammarAccess.getSessionReconnaissanceAccess().getScoreKeyword_3());
            		
            // InternalAfroShazamDsl.g:528:3: ( (lv_scoreConfiance_4_0= RULE_SCORE ) )
            // InternalAfroShazamDsl.g:529:4: (lv_scoreConfiance_4_0= RULE_SCORE )
            {
            // InternalAfroShazamDsl.g:529:4: (lv_scoreConfiance_4_0= RULE_SCORE )
            // InternalAfroShazamDsl.g:530:5: lv_scoreConfiance_4_0= RULE_SCORE
            {
            lv_scoreConfiance_4_0=(Token)match(input,RULE_SCORE,FOLLOW_23); 

            					newLeafNode(lv_scoreConfiance_4_0, grammarAccess.getSessionReconnaissanceAccess().getScoreConfianceSCORETerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSessionReconnaissanceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"scoreConfiance",
            						lv_scoreConfiance_4_0,
            						"org.enspd.afroshazam.dsl.AfroShazamDsl.SCORE");
            				

            }


            }

            otherlv_5=(Token)match(input,30,FOLLOW_7); 

            			newLeafNode(otherlv_5, grammarAccess.getSessionReconnaissanceAccess().getMatchKeyword_5());
            		
            // InternalAfroShazamDsl.g:550:3: ( (otherlv_6= RULE_STRING ) )
            // InternalAfroShazamDsl.g:551:4: (otherlv_6= RULE_STRING )
            {
            // InternalAfroShazamDsl.g:551:4: (otherlv_6= RULE_STRING )
            // InternalAfroShazamDsl.g:552:5: otherlv_6= RULE_STRING
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSessionReconnaissanceRule());
            					}
            				
            otherlv_6=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(otherlv_6, grammarAccess.getSessionReconnaissanceAccess().getMorceauDetecteMorceauCrossReference_6_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSessionReconnaissance"


    // $ANTLR start "ruleGenreAfricain"
    // InternalAfroShazamDsl.g:567:1: ruleGenreAfricain returns [Enumerator current=null] : ( (enumLiteral_0= 'BIKUTSI' ) | (enumLiteral_1= 'MAKOSSA' ) | (enumLiteral_2= 'AFROBEATS' ) | (enumLiteral_3= 'AMAPIANO' ) | (enumLiteral_4= 'NDOMBOLO' ) | (enumLiteral_5= 'COUPE_DECALE' ) ) ;
    public final Enumerator ruleGenreAfricain() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;


        	enterRule();

        try {
            // InternalAfroShazamDsl.g:573:2: ( ( (enumLiteral_0= 'BIKUTSI' ) | (enumLiteral_1= 'MAKOSSA' ) | (enumLiteral_2= 'AFROBEATS' ) | (enumLiteral_3= 'AMAPIANO' ) | (enumLiteral_4= 'NDOMBOLO' ) | (enumLiteral_5= 'COUPE_DECALE' ) ) )
            // InternalAfroShazamDsl.g:574:2: ( (enumLiteral_0= 'BIKUTSI' ) | (enumLiteral_1= 'MAKOSSA' ) | (enumLiteral_2= 'AFROBEATS' ) | (enumLiteral_3= 'AMAPIANO' ) | (enumLiteral_4= 'NDOMBOLO' ) | (enumLiteral_5= 'COUPE_DECALE' ) )
            {
            // InternalAfroShazamDsl.g:574:2: ( (enumLiteral_0= 'BIKUTSI' ) | (enumLiteral_1= 'MAKOSSA' ) | (enumLiteral_2= 'AFROBEATS' ) | (enumLiteral_3= 'AMAPIANO' ) | (enumLiteral_4= 'NDOMBOLO' ) | (enumLiteral_5= 'COUPE_DECALE' ) )
            int alt6=6;
            switch ( input.LA(1) ) {
            case 31:
                {
                alt6=1;
                }
                break;
            case 32:
                {
                alt6=2;
                }
                break;
            case 33:
                {
                alt6=3;
                }
                break;
            case 34:
                {
                alt6=4;
                }
                break;
            case 35:
                {
                alt6=5;
                }
                break;
            case 36:
                {
                alt6=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }

            switch (alt6) {
                case 1 :
                    // InternalAfroShazamDsl.g:575:3: (enumLiteral_0= 'BIKUTSI' )
                    {
                    // InternalAfroShazamDsl.g:575:3: (enumLiteral_0= 'BIKUTSI' )
                    // InternalAfroShazamDsl.g:576:4: enumLiteral_0= 'BIKUTSI'
                    {
                    enumLiteral_0=(Token)match(input,31,FOLLOW_2); 

                    				current = grammarAccess.getGenreAfricainAccess().getBIKUTSIEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getGenreAfricainAccess().getBIKUTSIEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalAfroShazamDsl.g:583:3: (enumLiteral_1= 'MAKOSSA' )
                    {
                    // InternalAfroShazamDsl.g:583:3: (enumLiteral_1= 'MAKOSSA' )
                    // InternalAfroShazamDsl.g:584:4: enumLiteral_1= 'MAKOSSA'
                    {
                    enumLiteral_1=(Token)match(input,32,FOLLOW_2); 

                    				current = grammarAccess.getGenreAfricainAccess().getMAKOSSAEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getGenreAfricainAccess().getMAKOSSAEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalAfroShazamDsl.g:591:3: (enumLiteral_2= 'AFROBEATS' )
                    {
                    // InternalAfroShazamDsl.g:591:3: (enumLiteral_2= 'AFROBEATS' )
                    // InternalAfroShazamDsl.g:592:4: enumLiteral_2= 'AFROBEATS'
                    {
                    enumLiteral_2=(Token)match(input,33,FOLLOW_2); 

                    				current = grammarAccess.getGenreAfricainAccess().getAFROBEATSEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getGenreAfricainAccess().getAFROBEATSEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalAfroShazamDsl.g:599:3: (enumLiteral_3= 'AMAPIANO' )
                    {
                    // InternalAfroShazamDsl.g:599:3: (enumLiteral_3= 'AMAPIANO' )
                    // InternalAfroShazamDsl.g:600:4: enumLiteral_3= 'AMAPIANO'
                    {
                    enumLiteral_3=(Token)match(input,34,FOLLOW_2); 

                    				current = grammarAccess.getGenreAfricainAccess().getAMAPIANOEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getGenreAfricainAccess().getAMAPIANOEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalAfroShazamDsl.g:607:3: (enumLiteral_4= 'NDOMBOLO' )
                    {
                    // InternalAfroShazamDsl.g:607:3: (enumLiteral_4= 'NDOMBOLO' )
                    // InternalAfroShazamDsl.g:608:4: enumLiteral_4= 'NDOMBOLO'
                    {
                    enumLiteral_4=(Token)match(input,35,FOLLOW_2); 

                    				current = grammarAccess.getGenreAfricainAccess().getNDOMBOLOEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getGenreAfricainAccess().getNDOMBOLOEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalAfroShazamDsl.g:615:3: (enumLiteral_5= 'COUPE_DECALE' )
                    {
                    // InternalAfroShazamDsl.g:615:3: (enumLiteral_5= 'COUPE_DECALE' )
                    // InternalAfroShazamDsl.g:616:4: enumLiteral_5= 'COUPE_DECALE'
                    {
                    enumLiteral_5=(Token)match(input,36,FOLLOW_2); 

                    				current = grammarAccess.getGenreAfricainAccess().getCOUPE_DECALEEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getGenreAfricainAccess().getCOUPE_DECALEEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleGenreAfricain"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x000000000802C000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000008024000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000008004000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000001F80000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000402000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000804000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000040000000L});

}