package org.enspd.afroshazam.dsl.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import org.enspd.afroshazam.dsl.services.AfroShazamDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalAfroShazamDslParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_INT", "RULE_SCORE", "RULE_ID", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'BIKUTSI'", "'MAKOSSA'", "'AFROBEATS'", "'AMAPIANO'", "'NDOMBOLO'", "'COUPE_DECALE'", "'plateforme'", "'{'", "'}'", "'artiste'", "'pays'", "'morceau'", "'genre'", "'duree'", "'empreinte'", "'par'", "','", "'parole'", "'['", "'@'", "'s]'", "'session'", "'extrait'", "'score'", "'match'"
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

    	public void setGrammarAccess(AfroShazamDslGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRulePlateforme"
    // InternalAfroShazamDsl.g:53:1: entryRulePlateforme : rulePlateforme EOF ;
    public final void entryRulePlateforme() throws RecognitionException {
        try {
            // InternalAfroShazamDsl.g:54:1: ( rulePlateforme EOF )
            // InternalAfroShazamDsl.g:55:1: rulePlateforme EOF
            {
             before(grammarAccess.getPlateformeRule()); 
            pushFollow(FOLLOW_1);
            rulePlateforme();

            state._fsp--;

             after(grammarAccess.getPlateformeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRulePlateforme"


    // $ANTLR start "rulePlateforme"
    // InternalAfroShazamDsl.g:62:1: rulePlateforme : ( ( rule__Plateforme__Group__0 ) ) ;
    public final void rulePlateforme() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:66:2: ( ( ( rule__Plateforme__Group__0 ) ) )
            // InternalAfroShazamDsl.g:67:2: ( ( rule__Plateforme__Group__0 ) )
            {
            // InternalAfroShazamDsl.g:67:2: ( ( rule__Plateforme__Group__0 ) )
            // InternalAfroShazamDsl.g:68:3: ( rule__Plateforme__Group__0 )
            {
             before(grammarAccess.getPlateformeAccess().getGroup()); 
            // InternalAfroShazamDsl.g:69:3: ( rule__Plateforme__Group__0 )
            // InternalAfroShazamDsl.g:69:4: rule__Plateforme__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Plateforme__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getPlateformeAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePlateforme"


    // $ANTLR start "entryRuleArtiste"
    // InternalAfroShazamDsl.g:78:1: entryRuleArtiste : ruleArtiste EOF ;
    public final void entryRuleArtiste() throws RecognitionException {
        try {
            // InternalAfroShazamDsl.g:79:1: ( ruleArtiste EOF )
            // InternalAfroShazamDsl.g:80:1: ruleArtiste EOF
            {
             before(grammarAccess.getArtisteRule()); 
            pushFollow(FOLLOW_1);
            ruleArtiste();

            state._fsp--;

             after(grammarAccess.getArtisteRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleArtiste"


    // $ANTLR start "ruleArtiste"
    // InternalAfroShazamDsl.g:87:1: ruleArtiste : ( ( rule__Artiste__Group__0 ) ) ;
    public final void ruleArtiste() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:91:2: ( ( ( rule__Artiste__Group__0 ) ) )
            // InternalAfroShazamDsl.g:92:2: ( ( rule__Artiste__Group__0 ) )
            {
            // InternalAfroShazamDsl.g:92:2: ( ( rule__Artiste__Group__0 ) )
            // InternalAfroShazamDsl.g:93:3: ( rule__Artiste__Group__0 )
            {
             before(grammarAccess.getArtisteAccess().getGroup()); 
            // InternalAfroShazamDsl.g:94:3: ( rule__Artiste__Group__0 )
            // InternalAfroShazamDsl.g:94:4: rule__Artiste__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Artiste__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getArtisteAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleArtiste"


    // $ANTLR start "entryRuleMorceau"
    // InternalAfroShazamDsl.g:103:1: entryRuleMorceau : ruleMorceau EOF ;
    public final void entryRuleMorceau() throws RecognitionException {
        try {
            // InternalAfroShazamDsl.g:104:1: ( ruleMorceau EOF )
            // InternalAfroShazamDsl.g:105:1: ruleMorceau EOF
            {
             before(grammarAccess.getMorceauRule()); 
            pushFollow(FOLLOW_1);
            ruleMorceau();

            state._fsp--;

             after(grammarAccess.getMorceauRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleMorceau"


    // $ANTLR start "ruleMorceau"
    // InternalAfroShazamDsl.g:112:1: ruleMorceau : ( ( rule__Morceau__Group__0 ) ) ;
    public final void ruleMorceau() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:116:2: ( ( ( rule__Morceau__Group__0 ) ) )
            // InternalAfroShazamDsl.g:117:2: ( ( rule__Morceau__Group__0 ) )
            {
            // InternalAfroShazamDsl.g:117:2: ( ( rule__Morceau__Group__0 ) )
            // InternalAfroShazamDsl.g:118:3: ( rule__Morceau__Group__0 )
            {
             before(grammarAccess.getMorceauAccess().getGroup()); 
            // InternalAfroShazamDsl.g:119:3: ( rule__Morceau__Group__0 )
            // InternalAfroShazamDsl.g:119:4: rule__Morceau__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getMorceauAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleMorceau"


    // $ANTLR start "entryRuleParole"
    // InternalAfroShazamDsl.g:128:1: entryRuleParole : ruleParole EOF ;
    public final void entryRuleParole() throws RecognitionException {
        try {
            // InternalAfroShazamDsl.g:129:1: ( ruleParole EOF )
            // InternalAfroShazamDsl.g:130:1: ruleParole EOF
            {
             before(grammarAccess.getParoleRule()); 
            pushFollow(FOLLOW_1);
            ruleParole();

            state._fsp--;

             after(grammarAccess.getParoleRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleParole"


    // $ANTLR start "ruleParole"
    // InternalAfroShazamDsl.g:137:1: ruleParole : ( ( rule__Parole__Group__0 ) ) ;
    public final void ruleParole() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:141:2: ( ( ( rule__Parole__Group__0 ) ) )
            // InternalAfroShazamDsl.g:142:2: ( ( rule__Parole__Group__0 ) )
            {
            // InternalAfroShazamDsl.g:142:2: ( ( rule__Parole__Group__0 ) )
            // InternalAfroShazamDsl.g:143:3: ( rule__Parole__Group__0 )
            {
             before(grammarAccess.getParoleAccess().getGroup()); 
            // InternalAfroShazamDsl.g:144:3: ( rule__Parole__Group__0 )
            // InternalAfroShazamDsl.g:144:4: rule__Parole__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Parole__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getParoleAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleParole"


    // $ANTLR start "entryRuleSessionReconnaissance"
    // InternalAfroShazamDsl.g:153:1: entryRuleSessionReconnaissance : ruleSessionReconnaissance EOF ;
    public final void entryRuleSessionReconnaissance() throws RecognitionException {
        try {
            // InternalAfroShazamDsl.g:154:1: ( ruleSessionReconnaissance EOF )
            // InternalAfroShazamDsl.g:155:1: ruleSessionReconnaissance EOF
            {
             before(grammarAccess.getSessionReconnaissanceRule()); 
            pushFollow(FOLLOW_1);
            ruleSessionReconnaissance();

            state._fsp--;

             after(grammarAccess.getSessionReconnaissanceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSessionReconnaissance"


    // $ANTLR start "ruleSessionReconnaissance"
    // InternalAfroShazamDsl.g:162:1: ruleSessionReconnaissance : ( ( rule__SessionReconnaissance__Group__0 ) ) ;
    public final void ruleSessionReconnaissance() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:166:2: ( ( ( rule__SessionReconnaissance__Group__0 ) ) )
            // InternalAfroShazamDsl.g:167:2: ( ( rule__SessionReconnaissance__Group__0 ) )
            {
            // InternalAfroShazamDsl.g:167:2: ( ( rule__SessionReconnaissance__Group__0 ) )
            // InternalAfroShazamDsl.g:168:3: ( rule__SessionReconnaissance__Group__0 )
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getGroup()); 
            // InternalAfroShazamDsl.g:169:3: ( rule__SessionReconnaissance__Group__0 )
            // InternalAfroShazamDsl.g:169:4: rule__SessionReconnaissance__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSessionReconnaissanceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSessionReconnaissance"


    // $ANTLR start "ruleGenreAfricain"
    // InternalAfroShazamDsl.g:178:1: ruleGenreAfricain : ( ( rule__GenreAfricain__Alternatives ) ) ;
    public final void ruleGenreAfricain() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:182:1: ( ( ( rule__GenreAfricain__Alternatives ) ) )
            // InternalAfroShazamDsl.g:183:2: ( ( rule__GenreAfricain__Alternatives ) )
            {
            // InternalAfroShazamDsl.g:183:2: ( ( rule__GenreAfricain__Alternatives ) )
            // InternalAfroShazamDsl.g:184:3: ( rule__GenreAfricain__Alternatives )
            {
             before(grammarAccess.getGenreAfricainAccess().getAlternatives()); 
            // InternalAfroShazamDsl.g:185:3: ( rule__GenreAfricain__Alternatives )
            // InternalAfroShazamDsl.g:185:4: rule__GenreAfricain__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__GenreAfricain__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getGenreAfricainAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleGenreAfricain"


    // $ANTLR start "rule__GenreAfricain__Alternatives"
    // InternalAfroShazamDsl.g:193:1: rule__GenreAfricain__Alternatives : ( ( ( 'BIKUTSI' ) ) | ( ( 'MAKOSSA' ) ) | ( ( 'AFROBEATS' ) ) | ( ( 'AMAPIANO' ) ) | ( ( 'NDOMBOLO' ) ) | ( ( 'COUPE_DECALE' ) ) );
    public final void rule__GenreAfricain__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:197:1: ( ( ( 'BIKUTSI' ) ) | ( ( 'MAKOSSA' ) ) | ( ( 'AFROBEATS' ) ) | ( ( 'AMAPIANO' ) ) | ( ( 'NDOMBOLO' ) ) | ( ( 'COUPE_DECALE' ) ) )
            int alt1=6;
            switch ( input.LA(1) ) {
            case 12:
                {
                alt1=1;
                }
                break;
            case 13:
                {
                alt1=2;
                }
                break;
            case 14:
                {
                alt1=3;
                }
                break;
            case 15:
                {
                alt1=4;
                }
                break;
            case 16:
                {
                alt1=5;
                }
                break;
            case 17:
                {
                alt1=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }

            switch (alt1) {
                case 1 :
                    // InternalAfroShazamDsl.g:198:2: ( ( 'BIKUTSI' ) )
                    {
                    // InternalAfroShazamDsl.g:198:2: ( ( 'BIKUTSI' ) )
                    // InternalAfroShazamDsl.g:199:3: ( 'BIKUTSI' )
                    {
                     before(grammarAccess.getGenreAfricainAccess().getBIKUTSIEnumLiteralDeclaration_0()); 
                    // InternalAfroShazamDsl.g:200:3: ( 'BIKUTSI' )
                    // InternalAfroShazamDsl.g:200:4: 'BIKUTSI'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getGenreAfricainAccess().getBIKUTSIEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalAfroShazamDsl.g:204:2: ( ( 'MAKOSSA' ) )
                    {
                    // InternalAfroShazamDsl.g:204:2: ( ( 'MAKOSSA' ) )
                    // InternalAfroShazamDsl.g:205:3: ( 'MAKOSSA' )
                    {
                     before(grammarAccess.getGenreAfricainAccess().getMAKOSSAEnumLiteralDeclaration_1()); 
                    // InternalAfroShazamDsl.g:206:3: ( 'MAKOSSA' )
                    // InternalAfroShazamDsl.g:206:4: 'MAKOSSA'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getGenreAfricainAccess().getMAKOSSAEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalAfroShazamDsl.g:210:2: ( ( 'AFROBEATS' ) )
                    {
                    // InternalAfroShazamDsl.g:210:2: ( ( 'AFROBEATS' ) )
                    // InternalAfroShazamDsl.g:211:3: ( 'AFROBEATS' )
                    {
                     before(grammarAccess.getGenreAfricainAccess().getAFROBEATSEnumLiteralDeclaration_2()); 
                    // InternalAfroShazamDsl.g:212:3: ( 'AFROBEATS' )
                    // InternalAfroShazamDsl.g:212:4: 'AFROBEATS'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getGenreAfricainAccess().getAFROBEATSEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalAfroShazamDsl.g:216:2: ( ( 'AMAPIANO' ) )
                    {
                    // InternalAfroShazamDsl.g:216:2: ( ( 'AMAPIANO' ) )
                    // InternalAfroShazamDsl.g:217:3: ( 'AMAPIANO' )
                    {
                     before(grammarAccess.getGenreAfricainAccess().getAMAPIANOEnumLiteralDeclaration_3()); 
                    // InternalAfroShazamDsl.g:218:3: ( 'AMAPIANO' )
                    // InternalAfroShazamDsl.g:218:4: 'AMAPIANO'
                    {
                    match(input,15,FOLLOW_2); 

                    }

                     after(grammarAccess.getGenreAfricainAccess().getAMAPIANOEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalAfroShazamDsl.g:222:2: ( ( 'NDOMBOLO' ) )
                    {
                    // InternalAfroShazamDsl.g:222:2: ( ( 'NDOMBOLO' ) )
                    // InternalAfroShazamDsl.g:223:3: ( 'NDOMBOLO' )
                    {
                     before(grammarAccess.getGenreAfricainAccess().getNDOMBOLOEnumLiteralDeclaration_4()); 
                    // InternalAfroShazamDsl.g:224:3: ( 'NDOMBOLO' )
                    // InternalAfroShazamDsl.g:224:4: 'NDOMBOLO'
                    {
                    match(input,16,FOLLOW_2); 

                    }

                     after(grammarAccess.getGenreAfricainAccess().getNDOMBOLOEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalAfroShazamDsl.g:228:2: ( ( 'COUPE_DECALE' ) )
                    {
                    // InternalAfroShazamDsl.g:228:2: ( ( 'COUPE_DECALE' ) )
                    // InternalAfroShazamDsl.g:229:3: ( 'COUPE_DECALE' )
                    {
                     before(grammarAccess.getGenreAfricainAccess().getCOUPE_DECALEEnumLiteralDeclaration_5()); 
                    // InternalAfroShazamDsl.g:230:3: ( 'COUPE_DECALE' )
                    // InternalAfroShazamDsl.g:230:4: 'COUPE_DECALE'
                    {
                    match(input,17,FOLLOW_2); 

                    }

                     after(grammarAccess.getGenreAfricainAccess().getCOUPE_DECALEEnumLiteralDeclaration_5()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__GenreAfricain__Alternatives"


    // $ANTLR start "rule__Plateforme__Group__0"
    // InternalAfroShazamDsl.g:238:1: rule__Plateforme__Group__0 : rule__Plateforme__Group__0__Impl rule__Plateforme__Group__1 ;
    public final void rule__Plateforme__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:242:1: ( rule__Plateforme__Group__0__Impl rule__Plateforme__Group__1 )
            // InternalAfroShazamDsl.g:243:2: rule__Plateforme__Group__0__Impl rule__Plateforme__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Plateforme__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Plateforme__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__0"


    // $ANTLR start "rule__Plateforme__Group__0__Impl"
    // InternalAfroShazamDsl.g:250:1: rule__Plateforme__Group__0__Impl : ( () ) ;
    public final void rule__Plateforme__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:254:1: ( ( () ) )
            // InternalAfroShazamDsl.g:255:1: ( () )
            {
            // InternalAfroShazamDsl.g:255:1: ( () )
            // InternalAfroShazamDsl.g:256:2: ()
            {
             before(grammarAccess.getPlateformeAccess().getPlateformeAction_0()); 
            // InternalAfroShazamDsl.g:257:2: ()
            // InternalAfroShazamDsl.g:257:3: 
            {
            }

             after(grammarAccess.getPlateformeAccess().getPlateformeAction_0()); 

            }


            }

        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__0__Impl"


    // $ANTLR start "rule__Plateforme__Group__1"
    // InternalAfroShazamDsl.g:265:1: rule__Plateforme__Group__1 : rule__Plateforme__Group__1__Impl rule__Plateforme__Group__2 ;
    public final void rule__Plateforme__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:269:1: ( rule__Plateforme__Group__1__Impl rule__Plateforme__Group__2 )
            // InternalAfroShazamDsl.g:270:2: rule__Plateforme__Group__1__Impl rule__Plateforme__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Plateforme__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Plateforme__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__1"


    // $ANTLR start "rule__Plateforme__Group__1__Impl"
    // InternalAfroShazamDsl.g:277:1: rule__Plateforme__Group__1__Impl : ( 'plateforme' ) ;
    public final void rule__Plateforme__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:281:1: ( ( 'plateforme' ) )
            // InternalAfroShazamDsl.g:282:1: ( 'plateforme' )
            {
            // InternalAfroShazamDsl.g:282:1: ( 'plateforme' )
            // InternalAfroShazamDsl.g:283:2: 'plateforme'
            {
             before(grammarAccess.getPlateformeAccess().getPlateformeKeyword_1()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getPlateformeAccess().getPlateformeKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__1__Impl"


    // $ANTLR start "rule__Plateforme__Group__2"
    // InternalAfroShazamDsl.g:292:1: rule__Plateforme__Group__2 : rule__Plateforme__Group__2__Impl rule__Plateforme__Group__3 ;
    public final void rule__Plateforme__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:296:1: ( rule__Plateforme__Group__2__Impl rule__Plateforme__Group__3 )
            // InternalAfroShazamDsl.g:297:2: rule__Plateforme__Group__2__Impl rule__Plateforme__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Plateforme__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Plateforme__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__2"


    // $ANTLR start "rule__Plateforme__Group__2__Impl"
    // InternalAfroShazamDsl.g:304:1: rule__Plateforme__Group__2__Impl : ( '{' ) ;
    public final void rule__Plateforme__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:308:1: ( ( '{' ) )
            // InternalAfroShazamDsl.g:309:1: ( '{' )
            {
            // InternalAfroShazamDsl.g:309:1: ( '{' )
            // InternalAfroShazamDsl.g:310:2: '{'
            {
             before(grammarAccess.getPlateformeAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getPlateformeAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__2__Impl"


    // $ANTLR start "rule__Plateforme__Group__3"
    // InternalAfroShazamDsl.g:319:1: rule__Plateforme__Group__3 : rule__Plateforme__Group__3__Impl rule__Plateforme__Group__4 ;
    public final void rule__Plateforme__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:323:1: ( rule__Plateforme__Group__3__Impl rule__Plateforme__Group__4 )
            // InternalAfroShazamDsl.g:324:2: rule__Plateforme__Group__3__Impl rule__Plateforme__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__Plateforme__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Plateforme__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__3"


    // $ANTLR start "rule__Plateforme__Group__3__Impl"
    // InternalAfroShazamDsl.g:331:1: rule__Plateforme__Group__3__Impl : ( ( rule__Plateforme__ArtistesAssignment_3 )* ) ;
    public final void rule__Plateforme__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:335:1: ( ( ( rule__Plateforme__ArtistesAssignment_3 )* ) )
            // InternalAfroShazamDsl.g:336:1: ( ( rule__Plateforme__ArtistesAssignment_3 )* )
            {
            // InternalAfroShazamDsl.g:336:1: ( ( rule__Plateforme__ArtistesAssignment_3 )* )
            // InternalAfroShazamDsl.g:337:2: ( rule__Plateforme__ArtistesAssignment_3 )*
            {
             before(grammarAccess.getPlateformeAccess().getArtistesAssignment_3()); 
            // InternalAfroShazamDsl.g:338:2: ( rule__Plateforme__ArtistesAssignment_3 )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==21) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:338:3: rule__Plateforme__ArtistesAssignment_3
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__Plateforme__ArtistesAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

             after(grammarAccess.getPlateformeAccess().getArtistesAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__3__Impl"


    // $ANTLR start "rule__Plateforme__Group__4"
    // InternalAfroShazamDsl.g:346:1: rule__Plateforme__Group__4 : rule__Plateforme__Group__4__Impl rule__Plateforme__Group__5 ;
    public final void rule__Plateforme__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:350:1: ( rule__Plateforme__Group__4__Impl rule__Plateforme__Group__5 )
            // InternalAfroShazamDsl.g:351:2: rule__Plateforme__Group__4__Impl rule__Plateforme__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__Plateforme__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Plateforme__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__4"


    // $ANTLR start "rule__Plateforme__Group__4__Impl"
    // InternalAfroShazamDsl.g:358:1: rule__Plateforme__Group__4__Impl : ( ( rule__Plateforme__MorceauxAssignment_4 )* ) ;
    public final void rule__Plateforme__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:362:1: ( ( ( rule__Plateforme__MorceauxAssignment_4 )* ) )
            // InternalAfroShazamDsl.g:363:1: ( ( rule__Plateforme__MorceauxAssignment_4 )* )
            {
            // InternalAfroShazamDsl.g:363:1: ( ( rule__Plateforme__MorceauxAssignment_4 )* )
            // InternalAfroShazamDsl.g:364:2: ( rule__Plateforme__MorceauxAssignment_4 )*
            {
             before(grammarAccess.getPlateformeAccess().getMorceauxAssignment_4()); 
            // InternalAfroShazamDsl.g:365:2: ( rule__Plateforme__MorceauxAssignment_4 )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==23) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:365:3: rule__Plateforme__MorceauxAssignment_4
            	    {
            	    pushFollow(FOLLOW_7);
            	    rule__Plateforme__MorceauxAssignment_4();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

             after(grammarAccess.getPlateformeAccess().getMorceauxAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__4__Impl"


    // $ANTLR start "rule__Plateforme__Group__5"
    // InternalAfroShazamDsl.g:373:1: rule__Plateforme__Group__5 : rule__Plateforme__Group__5__Impl rule__Plateforme__Group__6 ;
    public final void rule__Plateforme__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:377:1: ( rule__Plateforme__Group__5__Impl rule__Plateforme__Group__6 )
            // InternalAfroShazamDsl.g:378:2: rule__Plateforme__Group__5__Impl rule__Plateforme__Group__6
            {
            pushFollow(FOLLOW_5);
            rule__Plateforme__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Plateforme__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__5"


    // $ANTLR start "rule__Plateforme__Group__5__Impl"
    // InternalAfroShazamDsl.g:385:1: rule__Plateforme__Group__5__Impl : ( ( rule__Plateforme__SessionsAssignment_5 )* ) ;
    public final void rule__Plateforme__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:389:1: ( ( ( rule__Plateforme__SessionsAssignment_5 )* ) )
            // InternalAfroShazamDsl.g:390:1: ( ( rule__Plateforme__SessionsAssignment_5 )* )
            {
            // InternalAfroShazamDsl.g:390:1: ( ( rule__Plateforme__SessionsAssignment_5 )* )
            // InternalAfroShazamDsl.g:391:2: ( rule__Plateforme__SessionsAssignment_5 )*
            {
             before(grammarAccess.getPlateformeAccess().getSessionsAssignment_5()); 
            // InternalAfroShazamDsl.g:392:2: ( rule__Plateforme__SessionsAssignment_5 )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==33) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:392:3: rule__Plateforme__SessionsAssignment_5
            	    {
            	    pushFollow(FOLLOW_8);
            	    rule__Plateforme__SessionsAssignment_5();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

             after(grammarAccess.getPlateformeAccess().getSessionsAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__5__Impl"


    // $ANTLR start "rule__Plateforme__Group__6"
    // InternalAfroShazamDsl.g:400:1: rule__Plateforme__Group__6 : rule__Plateforme__Group__6__Impl ;
    public final void rule__Plateforme__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:404:1: ( rule__Plateforme__Group__6__Impl )
            // InternalAfroShazamDsl.g:405:2: rule__Plateforme__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Plateforme__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__6"


    // $ANTLR start "rule__Plateforme__Group__6__Impl"
    // InternalAfroShazamDsl.g:411:1: rule__Plateforme__Group__6__Impl : ( '}' ) ;
    public final void rule__Plateforme__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:415:1: ( ( '}' ) )
            // InternalAfroShazamDsl.g:416:1: ( '}' )
            {
            // InternalAfroShazamDsl.g:416:1: ( '}' )
            // InternalAfroShazamDsl.g:417:2: '}'
            {
             before(grammarAccess.getPlateformeAccess().getRightCurlyBracketKeyword_6()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getPlateformeAccess().getRightCurlyBracketKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__Group__6__Impl"


    // $ANTLR start "rule__Artiste__Group__0"
    // InternalAfroShazamDsl.g:427:1: rule__Artiste__Group__0 : rule__Artiste__Group__0__Impl rule__Artiste__Group__1 ;
    public final void rule__Artiste__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:431:1: ( rule__Artiste__Group__0__Impl rule__Artiste__Group__1 )
            // InternalAfroShazamDsl.g:432:2: rule__Artiste__Group__0__Impl rule__Artiste__Group__1
            {
            pushFollow(FOLLOW_9);
            rule__Artiste__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Artiste__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__Group__0"


    // $ANTLR start "rule__Artiste__Group__0__Impl"
    // InternalAfroShazamDsl.g:439:1: rule__Artiste__Group__0__Impl : ( 'artiste' ) ;
    public final void rule__Artiste__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:443:1: ( ( 'artiste' ) )
            // InternalAfroShazamDsl.g:444:1: ( 'artiste' )
            {
            // InternalAfroShazamDsl.g:444:1: ( 'artiste' )
            // InternalAfroShazamDsl.g:445:2: 'artiste'
            {
             before(grammarAccess.getArtisteAccess().getArtisteKeyword_0()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getArtisteAccess().getArtisteKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__Group__0__Impl"


    // $ANTLR start "rule__Artiste__Group__1"
    // InternalAfroShazamDsl.g:454:1: rule__Artiste__Group__1 : rule__Artiste__Group__1__Impl rule__Artiste__Group__2 ;
    public final void rule__Artiste__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:458:1: ( rule__Artiste__Group__1__Impl rule__Artiste__Group__2 )
            // InternalAfroShazamDsl.g:459:2: rule__Artiste__Group__1__Impl rule__Artiste__Group__2
            {
            pushFollow(FOLLOW_10);
            rule__Artiste__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Artiste__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__Group__1"


    // $ANTLR start "rule__Artiste__Group__1__Impl"
    // InternalAfroShazamDsl.g:466:1: rule__Artiste__Group__1__Impl : ( ( rule__Artiste__NomAssignment_1 ) ) ;
    public final void rule__Artiste__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:470:1: ( ( ( rule__Artiste__NomAssignment_1 ) ) )
            // InternalAfroShazamDsl.g:471:1: ( ( rule__Artiste__NomAssignment_1 ) )
            {
            // InternalAfroShazamDsl.g:471:1: ( ( rule__Artiste__NomAssignment_1 ) )
            // InternalAfroShazamDsl.g:472:2: ( rule__Artiste__NomAssignment_1 )
            {
             before(grammarAccess.getArtisteAccess().getNomAssignment_1()); 
            // InternalAfroShazamDsl.g:473:2: ( rule__Artiste__NomAssignment_1 )
            // InternalAfroShazamDsl.g:473:3: rule__Artiste__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Artiste__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getArtisteAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__Group__1__Impl"


    // $ANTLR start "rule__Artiste__Group__2"
    // InternalAfroShazamDsl.g:481:1: rule__Artiste__Group__2 : rule__Artiste__Group__2__Impl rule__Artiste__Group__3 ;
    public final void rule__Artiste__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:485:1: ( rule__Artiste__Group__2__Impl rule__Artiste__Group__3 )
            // InternalAfroShazamDsl.g:486:2: rule__Artiste__Group__2__Impl rule__Artiste__Group__3
            {
            pushFollow(FOLLOW_9);
            rule__Artiste__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Artiste__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__Group__2"


    // $ANTLR start "rule__Artiste__Group__2__Impl"
    // InternalAfroShazamDsl.g:493:1: rule__Artiste__Group__2__Impl : ( 'pays' ) ;
    public final void rule__Artiste__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:497:1: ( ( 'pays' ) )
            // InternalAfroShazamDsl.g:498:1: ( 'pays' )
            {
            // InternalAfroShazamDsl.g:498:1: ( 'pays' )
            // InternalAfroShazamDsl.g:499:2: 'pays'
            {
             before(grammarAccess.getArtisteAccess().getPaysKeyword_2()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getArtisteAccess().getPaysKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__Group__2__Impl"


    // $ANTLR start "rule__Artiste__Group__3"
    // InternalAfroShazamDsl.g:508:1: rule__Artiste__Group__3 : rule__Artiste__Group__3__Impl ;
    public final void rule__Artiste__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:512:1: ( rule__Artiste__Group__3__Impl )
            // InternalAfroShazamDsl.g:513:2: rule__Artiste__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Artiste__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__Group__3"


    // $ANTLR start "rule__Artiste__Group__3__Impl"
    // InternalAfroShazamDsl.g:519:1: rule__Artiste__Group__3__Impl : ( ( rule__Artiste__PaysOrigineAssignment_3 ) ) ;
    public final void rule__Artiste__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:523:1: ( ( ( rule__Artiste__PaysOrigineAssignment_3 ) ) )
            // InternalAfroShazamDsl.g:524:1: ( ( rule__Artiste__PaysOrigineAssignment_3 ) )
            {
            // InternalAfroShazamDsl.g:524:1: ( ( rule__Artiste__PaysOrigineAssignment_3 ) )
            // InternalAfroShazamDsl.g:525:2: ( rule__Artiste__PaysOrigineAssignment_3 )
            {
             before(grammarAccess.getArtisteAccess().getPaysOrigineAssignment_3()); 
            // InternalAfroShazamDsl.g:526:2: ( rule__Artiste__PaysOrigineAssignment_3 )
            // InternalAfroShazamDsl.g:526:3: rule__Artiste__PaysOrigineAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Artiste__PaysOrigineAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getArtisteAccess().getPaysOrigineAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__Group__3__Impl"


    // $ANTLR start "rule__Morceau__Group__0"
    // InternalAfroShazamDsl.g:535:1: rule__Morceau__Group__0 : rule__Morceau__Group__0__Impl rule__Morceau__Group__1 ;
    public final void rule__Morceau__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:539:1: ( rule__Morceau__Group__0__Impl rule__Morceau__Group__1 )
            // InternalAfroShazamDsl.g:540:2: rule__Morceau__Group__0__Impl rule__Morceau__Group__1
            {
            pushFollow(FOLLOW_9);
            rule__Morceau__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__0"


    // $ANTLR start "rule__Morceau__Group__0__Impl"
    // InternalAfroShazamDsl.g:547:1: rule__Morceau__Group__0__Impl : ( 'morceau' ) ;
    public final void rule__Morceau__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:551:1: ( ( 'morceau' ) )
            // InternalAfroShazamDsl.g:552:1: ( 'morceau' )
            {
            // InternalAfroShazamDsl.g:552:1: ( 'morceau' )
            // InternalAfroShazamDsl.g:553:2: 'morceau'
            {
             before(grammarAccess.getMorceauAccess().getMorceauKeyword_0()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getMorceauKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__0__Impl"


    // $ANTLR start "rule__Morceau__Group__1"
    // InternalAfroShazamDsl.g:562:1: rule__Morceau__Group__1 : rule__Morceau__Group__1__Impl rule__Morceau__Group__2 ;
    public final void rule__Morceau__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:566:1: ( rule__Morceau__Group__1__Impl rule__Morceau__Group__2 )
            // InternalAfroShazamDsl.g:567:2: rule__Morceau__Group__1__Impl rule__Morceau__Group__2
            {
            pushFollow(FOLLOW_11);
            rule__Morceau__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__1"


    // $ANTLR start "rule__Morceau__Group__1__Impl"
    // InternalAfroShazamDsl.g:574:1: rule__Morceau__Group__1__Impl : ( ( rule__Morceau__TitreAssignment_1 ) ) ;
    public final void rule__Morceau__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:578:1: ( ( ( rule__Morceau__TitreAssignment_1 ) ) )
            // InternalAfroShazamDsl.g:579:1: ( ( rule__Morceau__TitreAssignment_1 ) )
            {
            // InternalAfroShazamDsl.g:579:1: ( ( rule__Morceau__TitreAssignment_1 ) )
            // InternalAfroShazamDsl.g:580:2: ( rule__Morceau__TitreAssignment_1 )
            {
             before(grammarAccess.getMorceauAccess().getTitreAssignment_1()); 
            // InternalAfroShazamDsl.g:581:2: ( rule__Morceau__TitreAssignment_1 )
            // InternalAfroShazamDsl.g:581:3: rule__Morceau__TitreAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__TitreAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getMorceauAccess().getTitreAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__1__Impl"


    // $ANTLR start "rule__Morceau__Group__2"
    // InternalAfroShazamDsl.g:589:1: rule__Morceau__Group__2 : rule__Morceau__Group__2__Impl rule__Morceau__Group__3 ;
    public final void rule__Morceau__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:593:1: ( rule__Morceau__Group__2__Impl rule__Morceau__Group__3 )
            // InternalAfroShazamDsl.g:594:2: rule__Morceau__Group__2__Impl rule__Morceau__Group__3
            {
            pushFollow(FOLLOW_12);
            rule__Morceau__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__2"


    // $ANTLR start "rule__Morceau__Group__2__Impl"
    // InternalAfroShazamDsl.g:601:1: rule__Morceau__Group__2__Impl : ( 'genre' ) ;
    public final void rule__Morceau__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:605:1: ( ( 'genre' ) )
            // InternalAfroShazamDsl.g:606:1: ( 'genre' )
            {
            // InternalAfroShazamDsl.g:606:1: ( 'genre' )
            // InternalAfroShazamDsl.g:607:2: 'genre'
            {
             before(grammarAccess.getMorceauAccess().getGenreKeyword_2()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getGenreKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__2__Impl"


    // $ANTLR start "rule__Morceau__Group__3"
    // InternalAfroShazamDsl.g:616:1: rule__Morceau__Group__3 : rule__Morceau__Group__3__Impl rule__Morceau__Group__4 ;
    public final void rule__Morceau__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:620:1: ( rule__Morceau__Group__3__Impl rule__Morceau__Group__4 )
            // InternalAfroShazamDsl.g:621:2: rule__Morceau__Group__3__Impl rule__Morceau__Group__4
            {
            pushFollow(FOLLOW_13);
            rule__Morceau__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__3"


    // $ANTLR start "rule__Morceau__Group__3__Impl"
    // InternalAfroShazamDsl.g:628:1: rule__Morceau__Group__3__Impl : ( ( rule__Morceau__GenreAssignment_3 ) ) ;
    public final void rule__Morceau__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:632:1: ( ( ( rule__Morceau__GenreAssignment_3 ) ) )
            // InternalAfroShazamDsl.g:633:1: ( ( rule__Morceau__GenreAssignment_3 ) )
            {
            // InternalAfroShazamDsl.g:633:1: ( ( rule__Morceau__GenreAssignment_3 ) )
            // InternalAfroShazamDsl.g:634:2: ( rule__Morceau__GenreAssignment_3 )
            {
             before(grammarAccess.getMorceauAccess().getGenreAssignment_3()); 
            // InternalAfroShazamDsl.g:635:2: ( rule__Morceau__GenreAssignment_3 )
            // InternalAfroShazamDsl.g:635:3: rule__Morceau__GenreAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__GenreAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getMorceauAccess().getGenreAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__3__Impl"


    // $ANTLR start "rule__Morceau__Group__4"
    // InternalAfroShazamDsl.g:643:1: rule__Morceau__Group__4 : rule__Morceau__Group__4__Impl rule__Morceau__Group__5 ;
    public final void rule__Morceau__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:647:1: ( rule__Morceau__Group__4__Impl rule__Morceau__Group__5 )
            // InternalAfroShazamDsl.g:648:2: rule__Morceau__Group__4__Impl rule__Morceau__Group__5
            {
            pushFollow(FOLLOW_14);
            rule__Morceau__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__4"


    // $ANTLR start "rule__Morceau__Group__4__Impl"
    // InternalAfroShazamDsl.g:655:1: rule__Morceau__Group__4__Impl : ( 'duree' ) ;
    public final void rule__Morceau__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:659:1: ( ( 'duree' ) )
            // InternalAfroShazamDsl.g:660:1: ( 'duree' )
            {
            // InternalAfroShazamDsl.g:660:1: ( 'duree' )
            // InternalAfroShazamDsl.g:661:2: 'duree'
            {
             before(grammarAccess.getMorceauAccess().getDureeKeyword_4()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getDureeKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__4__Impl"


    // $ANTLR start "rule__Morceau__Group__5"
    // InternalAfroShazamDsl.g:670:1: rule__Morceau__Group__5 : rule__Morceau__Group__5__Impl rule__Morceau__Group__6 ;
    public final void rule__Morceau__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:674:1: ( rule__Morceau__Group__5__Impl rule__Morceau__Group__6 )
            // InternalAfroShazamDsl.g:675:2: rule__Morceau__Group__5__Impl rule__Morceau__Group__6
            {
            pushFollow(FOLLOW_15);
            rule__Morceau__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__5"


    // $ANTLR start "rule__Morceau__Group__5__Impl"
    // InternalAfroShazamDsl.g:682:1: rule__Morceau__Group__5__Impl : ( ( rule__Morceau__DureeSecondesAssignment_5 ) ) ;
    public final void rule__Morceau__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:686:1: ( ( ( rule__Morceau__DureeSecondesAssignment_5 ) ) )
            // InternalAfroShazamDsl.g:687:1: ( ( rule__Morceau__DureeSecondesAssignment_5 ) )
            {
            // InternalAfroShazamDsl.g:687:1: ( ( rule__Morceau__DureeSecondesAssignment_5 ) )
            // InternalAfroShazamDsl.g:688:2: ( rule__Morceau__DureeSecondesAssignment_5 )
            {
             before(grammarAccess.getMorceauAccess().getDureeSecondesAssignment_5()); 
            // InternalAfroShazamDsl.g:689:2: ( rule__Morceau__DureeSecondesAssignment_5 )
            // InternalAfroShazamDsl.g:689:3: rule__Morceau__DureeSecondesAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__DureeSecondesAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getMorceauAccess().getDureeSecondesAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__5__Impl"


    // $ANTLR start "rule__Morceau__Group__6"
    // InternalAfroShazamDsl.g:697:1: rule__Morceau__Group__6 : rule__Morceau__Group__6__Impl rule__Morceau__Group__7 ;
    public final void rule__Morceau__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:701:1: ( rule__Morceau__Group__6__Impl rule__Morceau__Group__7 )
            // InternalAfroShazamDsl.g:702:2: rule__Morceau__Group__6__Impl rule__Morceau__Group__7
            {
            pushFollow(FOLLOW_9);
            rule__Morceau__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__6"


    // $ANTLR start "rule__Morceau__Group__6__Impl"
    // InternalAfroShazamDsl.g:709:1: rule__Morceau__Group__6__Impl : ( 'empreinte' ) ;
    public final void rule__Morceau__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:713:1: ( ( 'empreinte' ) )
            // InternalAfroShazamDsl.g:714:1: ( 'empreinte' )
            {
            // InternalAfroShazamDsl.g:714:1: ( 'empreinte' )
            // InternalAfroShazamDsl.g:715:2: 'empreinte'
            {
             before(grammarAccess.getMorceauAccess().getEmpreinteKeyword_6()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getEmpreinteKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__6__Impl"


    // $ANTLR start "rule__Morceau__Group__7"
    // InternalAfroShazamDsl.g:724:1: rule__Morceau__Group__7 : rule__Morceau__Group__7__Impl rule__Morceau__Group__8 ;
    public final void rule__Morceau__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:728:1: ( rule__Morceau__Group__7__Impl rule__Morceau__Group__8 )
            // InternalAfroShazamDsl.g:729:2: rule__Morceau__Group__7__Impl rule__Morceau__Group__8
            {
            pushFollow(FOLLOW_16);
            rule__Morceau__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__7"


    // $ANTLR start "rule__Morceau__Group__7__Impl"
    // InternalAfroShazamDsl.g:736:1: rule__Morceau__Group__7__Impl : ( ( rule__Morceau__EmpreinteAudioAssignment_7 ) ) ;
    public final void rule__Morceau__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:740:1: ( ( ( rule__Morceau__EmpreinteAudioAssignment_7 ) ) )
            // InternalAfroShazamDsl.g:741:1: ( ( rule__Morceau__EmpreinteAudioAssignment_7 ) )
            {
            // InternalAfroShazamDsl.g:741:1: ( ( rule__Morceau__EmpreinteAudioAssignment_7 ) )
            // InternalAfroShazamDsl.g:742:2: ( rule__Morceau__EmpreinteAudioAssignment_7 )
            {
             before(grammarAccess.getMorceauAccess().getEmpreinteAudioAssignment_7()); 
            // InternalAfroShazamDsl.g:743:2: ( rule__Morceau__EmpreinteAudioAssignment_7 )
            // InternalAfroShazamDsl.g:743:3: rule__Morceau__EmpreinteAudioAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__EmpreinteAudioAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getMorceauAccess().getEmpreinteAudioAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__7__Impl"


    // $ANTLR start "rule__Morceau__Group__8"
    // InternalAfroShazamDsl.g:751:1: rule__Morceau__Group__8 : rule__Morceau__Group__8__Impl rule__Morceau__Group__9 ;
    public final void rule__Morceau__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:755:1: ( rule__Morceau__Group__8__Impl rule__Morceau__Group__9 )
            // InternalAfroShazamDsl.g:756:2: rule__Morceau__Group__8__Impl rule__Morceau__Group__9
            {
            pushFollow(FOLLOW_9);
            rule__Morceau__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__8"


    // $ANTLR start "rule__Morceau__Group__8__Impl"
    // InternalAfroShazamDsl.g:763:1: rule__Morceau__Group__8__Impl : ( 'par' ) ;
    public final void rule__Morceau__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:767:1: ( ( 'par' ) )
            // InternalAfroShazamDsl.g:768:1: ( 'par' )
            {
            // InternalAfroShazamDsl.g:768:1: ( 'par' )
            // InternalAfroShazamDsl.g:769:2: 'par'
            {
             before(grammarAccess.getMorceauAccess().getParKeyword_8()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getParKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__8__Impl"


    // $ANTLR start "rule__Morceau__Group__9"
    // InternalAfroShazamDsl.g:778:1: rule__Morceau__Group__9 : rule__Morceau__Group__9__Impl rule__Morceau__Group__10 ;
    public final void rule__Morceau__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:782:1: ( rule__Morceau__Group__9__Impl rule__Morceau__Group__10 )
            // InternalAfroShazamDsl.g:783:2: rule__Morceau__Group__9__Impl rule__Morceau__Group__10
            {
            pushFollow(FOLLOW_17);
            rule__Morceau__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__9"


    // $ANTLR start "rule__Morceau__Group__9__Impl"
    // InternalAfroShazamDsl.g:790:1: rule__Morceau__Group__9__Impl : ( ( rule__Morceau__InterpretesAssignment_9 ) ) ;
    public final void rule__Morceau__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:794:1: ( ( ( rule__Morceau__InterpretesAssignment_9 ) ) )
            // InternalAfroShazamDsl.g:795:1: ( ( rule__Morceau__InterpretesAssignment_9 ) )
            {
            // InternalAfroShazamDsl.g:795:1: ( ( rule__Morceau__InterpretesAssignment_9 ) )
            // InternalAfroShazamDsl.g:796:2: ( rule__Morceau__InterpretesAssignment_9 )
            {
             before(grammarAccess.getMorceauAccess().getInterpretesAssignment_9()); 
            // InternalAfroShazamDsl.g:797:2: ( rule__Morceau__InterpretesAssignment_9 )
            // InternalAfroShazamDsl.g:797:3: rule__Morceau__InterpretesAssignment_9
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__InterpretesAssignment_9();

            state._fsp--;


            }

             after(grammarAccess.getMorceauAccess().getInterpretesAssignment_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__9__Impl"


    // $ANTLR start "rule__Morceau__Group__10"
    // InternalAfroShazamDsl.g:805:1: rule__Morceau__Group__10 : rule__Morceau__Group__10__Impl rule__Morceau__Group__11 ;
    public final void rule__Morceau__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:809:1: ( rule__Morceau__Group__10__Impl rule__Morceau__Group__11 )
            // InternalAfroShazamDsl.g:810:2: rule__Morceau__Group__10__Impl rule__Morceau__Group__11
            {
            pushFollow(FOLLOW_17);
            rule__Morceau__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__10"


    // $ANTLR start "rule__Morceau__Group__10__Impl"
    // InternalAfroShazamDsl.g:817:1: rule__Morceau__Group__10__Impl : ( ( rule__Morceau__Group_10__0 )* ) ;
    public final void rule__Morceau__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:821:1: ( ( ( rule__Morceau__Group_10__0 )* ) )
            // InternalAfroShazamDsl.g:822:1: ( ( rule__Morceau__Group_10__0 )* )
            {
            // InternalAfroShazamDsl.g:822:1: ( ( rule__Morceau__Group_10__0 )* )
            // InternalAfroShazamDsl.g:823:2: ( rule__Morceau__Group_10__0 )*
            {
             before(grammarAccess.getMorceauAccess().getGroup_10()); 
            // InternalAfroShazamDsl.g:824:2: ( rule__Morceau__Group_10__0 )*
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==28) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:824:3: rule__Morceau__Group_10__0
            	    {
            	    pushFollow(FOLLOW_18);
            	    rule__Morceau__Group_10__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop5;
                }
            } while (true);

             after(grammarAccess.getMorceauAccess().getGroup_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__10__Impl"


    // $ANTLR start "rule__Morceau__Group__11"
    // InternalAfroShazamDsl.g:832:1: rule__Morceau__Group__11 : rule__Morceau__Group__11__Impl rule__Morceau__Group__12 ;
    public final void rule__Morceau__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:836:1: ( rule__Morceau__Group__11__Impl rule__Morceau__Group__12 )
            // InternalAfroShazamDsl.g:837:2: rule__Morceau__Group__11__Impl rule__Morceau__Group__12
            {
            pushFollow(FOLLOW_19);
            rule__Morceau__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__11"


    // $ANTLR start "rule__Morceau__Group__11__Impl"
    // InternalAfroShazamDsl.g:844:1: rule__Morceau__Group__11__Impl : ( '{' ) ;
    public final void rule__Morceau__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:848:1: ( ( '{' ) )
            // InternalAfroShazamDsl.g:849:1: ( '{' )
            {
            // InternalAfroShazamDsl.g:849:1: ( '{' )
            // InternalAfroShazamDsl.g:850:2: '{'
            {
             before(grammarAccess.getMorceauAccess().getLeftCurlyBracketKeyword_11()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getLeftCurlyBracketKeyword_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__11__Impl"


    // $ANTLR start "rule__Morceau__Group__12"
    // InternalAfroShazamDsl.g:859:1: rule__Morceau__Group__12 : rule__Morceau__Group__12__Impl rule__Morceau__Group__13 ;
    public final void rule__Morceau__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:863:1: ( rule__Morceau__Group__12__Impl rule__Morceau__Group__13 )
            // InternalAfroShazamDsl.g:864:2: rule__Morceau__Group__12__Impl rule__Morceau__Group__13
            {
            pushFollow(FOLLOW_19);
            rule__Morceau__Group__12__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group__13();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__12"


    // $ANTLR start "rule__Morceau__Group__12__Impl"
    // InternalAfroShazamDsl.g:871:1: rule__Morceau__Group__12__Impl : ( ( rule__Morceau__ParolesAssignment_12 )* ) ;
    public final void rule__Morceau__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:875:1: ( ( ( rule__Morceau__ParolesAssignment_12 )* ) )
            // InternalAfroShazamDsl.g:876:1: ( ( rule__Morceau__ParolesAssignment_12 )* )
            {
            // InternalAfroShazamDsl.g:876:1: ( ( rule__Morceau__ParolesAssignment_12 )* )
            // InternalAfroShazamDsl.g:877:2: ( rule__Morceau__ParolesAssignment_12 )*
            {
             before(grammarAccess.getMorceauAccess().getParolesAssignment_12()); 
            // InternalAfroShazamDsl.g:878:2: ( rule__Morceau__ParolesAssignment_12 )*
            loop6:
            do {
                int alt6=2;
                int LA6_0 = input.LA(1);

                if ( (LA6_0==29) ) {
                    alt6=1;
                }


                switch (alt6) {
            	case 1 :
            	    // InternalAfroShazamDsl.g:878:3: rule__Morceau__ParolesAssignment_12
            	    {
            	    pushFollow(FOLLOW_20);
            	    rule__Morceau__ParolesAssignment_12();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop6;
                }
            } while (true);

             after(grammarAccess.getMorceauAccess().getParolesAssignment_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__12__Impl"


    // $ANTLR start "rule__Morceau__Group__13"
    // InternalAfroShazamDsl.g:886:1: rule__Morceau__Group__13 : rule__Morceau__Group__13__Impl ;
    public final void rule__Morceau__Group__13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:890:1: ( rule__Morceau__Group__13__Impl )
            // InternalAfroShazamDsl.g:891:2: rule__Morceau__Group__13__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__Group__13__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__13"


    // $ANTLR start "rule__Morceau__Group__13__Impl"
    // InternalAfroShazamDsl.g:897:1: rule__Morceau__Group__13__Impl : ( '}' ) ;
    public final void rule__Morceau__Group__13__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:901:1: ( ( '}' ) )
            // InternalAfroShazamDsl.g:902:1: ( '}' )
            {
            // InternalAfroShazamDsl.g:902:1: ( '}' )
            // InternalAfroShazamDsl.g:903:2: '}'
            {
             before(grammarAccess.getMorceauAccess().getRightCurlyBracketKeyword_13()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getRightCurlyBracketKeyword_13()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group__13__Impl"


    // $ANTLR start "rule__Morceau__Group_10__0"
    // InternalAfroShazamDsl.g:913:1: rule__Morceau__Group_10__0 : rule__Morceau__Group_10__0__Impl rule__Morceau__Group_10__1 ;
    public final void rule__Morceau__Group_10__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:917:1: ( rule__Morceau__Group_10__0__Impl rule__Morceau__Group_10__1 )
            // InternalAfroShazamDsl.g:918:2: rule__Morceau__Group_10__0__Impl rule__Morceau__Group_10__1
            {
            pushFollow(FOLLOW_9);
            rule__Morceau__Group_10__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Morceau__Group_10__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group_10__0"


    // $ANTLR start "rule__Morceau__Group_10__0__Impl"
    // InternalAfroShazamDsl.g:925:1: rule__Morceau__Group_10__0__Impl : ( ',' ) ;
    public final void rule__Morceau__Group_10__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:929:1: ( ( ',' ) )
            // InternalAfroShazamDsl.g:930:1: ( ',' )
            {
            // InternalAfroShazamDsl.g:930:1: ( ',' )
            // InternalAfroShazamDsl.g:931:2: ','
            {
             before(grammarAccess.getMorceauAccess().getCommaKeyword_10_0()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getCommaKeyword_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group_10__0__Impl"


    // $ANTLR start "rule__Morceau__Group_10__1"
    // InternalAfroShazamDsl.g:940:1: rule__Morceau__Group_10__1 : rule__Morceau__Group_10__1__Impl ;
    public final void rule__Morceau__Group_10__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:944:1: ( rule__Morceau__Group_10__1__Impl )
            // InternalAfroShazamDsl.g:945:2: rule__Morceau__Group_10__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__Group_10__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group_10__1"


    // $ANTLR start "rule__Morceau__Group_10__1__Impl"
    // InternalAfroShazamDsl.g:951:1: rule__Morceau__Group_10__1__Impl : ( ( rule__Morceau__InterpretesAssignment_10_1 ) ) ;
    public final void rule__Morceau__Group_10__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:955:1: ( ( ( rule__Morceau__InterpretesAssignment_10_1 ) ) )
            // InternalAfroShazamDsl.g:956:1: ( ( rule__Morceau__InterpretesAssignment_10_1 ) )
            {
            // InternalAfroShazamDsl.g:956:1: ( ( rule__Morceau__InterpretesAssignment_10_1 ) )
            // InternalAfroShazamDsl.g:957:2: ( rule__Morceau__InterpretesAssignment_10_1 )
            {
             before(grammarAccess.getMorceauAccess().getInterpretesAssignment_10_1()); 
            // InternalAfroShazamDsl.g:958:2: ( rule__Morceau__InterpretesAssignment_10_1 )
            // InternalAfroShazamDsl.g:958:3: rule__Morceau__InterpretesAssignment_10_1
            {
            pushFollow(FOLLOW_2);
            rule__Morceau__InterpretesAssignment_10_1();

            state._fsp--;


            }

             after(grammarAccess.getMorceauAccess().getInterpretesAssignment_10_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__Group_10__1__Impl"


    // $ANTLR start "rule__Parole__Group__0"
    // InternalAfroShazamDsl.g:967:1: rule__Parole__Group__0 : rule__Parole__Group__0__Impl rule__Parole__Group__1 ;
    public final void rule__Parole__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:971:1: ( rule__Parole__Group__0__Impl rule__Parole__Group__1 )
            // InternalAfroShazamDsl.g:972:2: rule__Parole__Group__0__Impl rule__Parole__Group__1
            {
            pushFollow(FOLLOW_21);
            rule__Parole__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Parole__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__0"


    // $ANTLR start "rule__Parole__Group__0__Impl"
    // InternalAfroShazamDsl.g:979:1: rule__Parole__Group__0__Impl : ( 'parole' ) ;
    public final void rule__Parole__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:983:1: ( ( 'parole' ) )
            // InternalAfroShazamDsl.g:984:1: ( 'parole' )
            {
            // InternalAfroShazamDsl.g:984:1: ( 'parole' )
            // InternalAfroShazamDsl.g:985:2: 'parole'
            {
             before(grammarAccess.getParoleAccess().getParoleKeyword_0()); 
            match(input,29,FOLLOW_2); 
             after(grammarAccess.getParoleAccess().getParoleKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__0__Impl"


    // $ANTLR start "rule__Parole__Group__1"
    // InternalAfroShazamDsl.g:994:1: rule__Parole__Group__1 : rule__Parole__Group__1__Impl rule__Parole__Group__2 ;
    public final void rule__Parole__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:998:1: ( rule__Parole__Group__1__Impl rule__Parole__Group__2 )
            // InternalAfroShazamDsl.g:999:2: rule__Parole__Group__1__Impl rule__Parole__Group__2
            {
            pushFollow(FOLLOW_9);
            rule__Parole__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Parole__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__1"


    // $ANTLR start "rule__Parole__Group__1__Impl"
    // InternalAfroShazamDsl.g:1006:1: rule__Parole__Group__1__Impl : ( '[' ) ;
    public final void rule__Parole__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1010:1: ( ( '[' ) )
            // InternalAfroShazamDsl.g:1011:1: ( '[' )
            {
            // InternalAfroShazamDsl.g:1011:1: ( '[' )
            // InternalAfroShazamDsl.g:1012:2: '['
            {
             before(grammarAccess.getParoleAccess().getLeftSquareBracketKeyword_1()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getParoleAccess().getLeftSquareBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__1__Impl"


    // $ANTLR start "rule__Parole__Group__2"
    // InternalAfroShazamDsl.g:1021:1: rule__Parole__Group__2 : rule__Parole__Group__2__Impl rule__Parole__Group__3 ;
    public final void rule__Parole__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1025:1: ( rule__Parole__Group__2__Impl rule__Parole__Group__3 )
            // InternalAfroShazamDsl.g:1026:2: rule__Parole__Group__2__Impl rule__Parole__Group__3
            {
            pushFollow(FOLLOW_22);
            rule__Parole__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Parole__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__2"


    // $ANTLR start "rule__Parole__Group__2__Impl"
    // InternalAfroShazamDsl.g:1033:1: rule__Parole__Group__2__Impl : ( ( rule__Parole__LangueAssignment_2 ) ) ;
    public final void rule__Parole__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1037:1: ( ( ( rule__Parole__LangueAssignment_2 ) ) )
            // InternalAfroShazamDsl.g:1038:1: ( ( rule__Parole__LangueAssignment_2 ) )
            {
            // InternalAfroShazamDsl.g:1038:1: ( ( rule__Parole__LangueAssignment_2 ) )
            // InternalAfroShazamDsl.g:1039:2: ( rule__Parole__LangueAssignment_2 )
            {
             before(grammarAccess.getParoleAccess().getLangueAssignment_2()); 
            // InternalAfroShazamDsl.g:1040:2: ( rule__Parole__LangueAssignment_2 )
            // InternalAfroShazamDsl.g:1040:3: rule__Parole__LangueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Parole__LangueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getParoleAccess().getLangueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__2__Impl"


    // $ANTLR start "rule__Parole__Group__3"
    // InternalAfroShazamDsl.g:1048:1: rule__Parole__Group__3 : rule__Parole__Group__3__Impl rule__Parole__Group__4 ;
    public final void rule__Parole__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1052:1: ( rule__Parole__Group__3__Impl rule__Parole__Group__4 )
            // InternalAfroShazamDsl.g:1053:2: rule__Parole__Group__3__Impl rule__Parole__Group__4
            {
            pushFollow(FOLLOW_14);
            rule__Parole__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Parole__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__3"


    // $ANTLR start "rule__Parole__Group__3__Impl"
    // InternalAfroShazamDsl.g:1060:1: rule__Parole__Group__3__Impl : ( '@' ) ;
    public final void rule__Parole__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1064:1: ( ( '@' ) )
            // InternalAfroShazamDsl.g:1065:1: ( '@' )
            {
            // InternalAfroShazamDsl.g:1065:1: ( '@' )
            // InternalAfroShazamDsl.g:1066:2: '@'
            {
             before(grammarAccess.getParoleAccess().getCommercialAtKeyword_3()); 
            match(input,31,FOLLOW_2); 
             after(grammarAccess.getParoleAccess().getCommercialAtKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__3__Impl"


    // $ANTLR start "rule__Parole__Group__4"
    // InternalAfroShazamDsl.g:1075:1: rule__Parole__Group__4 : rule__Parole__Group__4__Impl rule__Parole__Group__5 ;
    public final void rule__Parole__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1079:1: ( rule__Parole__Group__4__Impl rule__Parole__Group__5 )
            // InternalAfroShazamDsl.g:1080:2: rule__Parole__Group__4__Impl rule__Parole__Group__5
            {
            pushFollow(FOLLOW_23);
            rule__Parole__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Parole__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__4"


    // $ANTLR start "rule__Parole__Group__4__Impl"
    // InternalAfroShazamDsl.g:1087:1: rule__Parole__Group__4__Impl : ( ( rule__Parole__SecondeDebutAssignment_4 ) ) ;
    public final void rule__Parole__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1091:1: ( ( ( rule__Parole__SecondeDebutAssignment_4 ) ) )
            // InternalAfroShazamDsl.g:1092:1: ( ( rule__Parole__SecondeDebutAssignment_4 ) )
            {
            // InternalAfroShazamDsl.g:1092:1: ( ( rule__Parole__SecondeDebutAssignment_4 ) )
            // InternalAfroShazamDsl.g:1093:2: ( rule__Parole__SecondeDebutAssignment_4 )
            {
             before(grammarAccess.getParoleAccess().getSecondeDebutAssignment_4()); 
            // InternalAfroShazamDsl.g:1094:2: ( rule__Parole__SecondeDebutAssignment_4 )
            // InternalAfroShazamDsl.g:1094:3: rule__Parole__SecondeDebutAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__Parole__SecondeDebutAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getParoleAccess().getSecondeDebutAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__4__Impl"


    // $ANTLR start "rule__Parole__Group__5"
    // InternalAfroShazamDsl.g:1102:1: rule__Parole__Group__5 : rule__Parole__Group__5__Impl rule__Parole__Group__6 ;
    public final void rule__Parole__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1106:1: ( rule__Parole__Group__5__Impl rule__Parole__Group__6 )
            // InternalAfroShazamDsl.g:1107:2: rule__Parole__Group__5__Impl rule__Parole__Group__6
            {
            pushFollow(FOLLOW_9);
            rule__Parole__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Parole__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__5"


    // $ANTLR start "rule__Parole__Group__5__Impl"
    // InternalAfroShazamDsl.g:1114:1: rule__Parole__Group__5__Impl : ( 's]' ) ;
    public final void rule__Parole__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1118:1: ( ( 's]' ) )
            // InternalAfroShazamDsl.g:1119:1: ( 's]' )
            {
            // InternalAfroShazamDsl.g:1119:1: ( 's]' )
            // InternalAfroShazamDsl.g:1120:2: 's]'
            {
             before(grammarAccess.getParoleAccess().getSKeyword_5()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getParoleAccess().getSKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__5__Impl"


    // $ANTLR start "rule__Parole__Group__6"
    // InternalAfroShazamDsl.g:1129:1: rule__Parole__Group__6 : rule__Parole__Group__6__Impl ;
    public final void rule__Parole__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1133:1: ( rule__Parole__Group__6__Impl )
            // InternalAfroShazamDsl.g:1134:2: rule__Parole__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Parole__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__6"


    // $ANTLR start "rule__Parole__Group__6__Impl"
    // InternalAfroShazamDsl.g:1140:1: rule__Parole__Group__6__Impl : ( ( rule__Parole__TexteAssignment_6 ) ) ;
    public final void rule__Parole__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1144:1: ( ( ( rule__Parole__TexteAssignment_6 ) ) )
            // InternalAfroShazamDsl.g:1145:1: ( ( rule__Parole__TexteAssignment_6 ) )
            {
            // InternalAfroShazamDsl.g:1145:1: ( ( rule__Parole__TexteAssignment_6 ) )
            // InternalAfroShazamDsl.g:1146:2: ( rule__Parole__TexteAssignment_6 )
            {
             before(grammarAccess.getParoleAccess().getTexteAssignment_6()); 
            // InternalAfroShazamDsl.g:1147:2: ( rule__Parole__TexteAssignment_6 )
            // InternalAfroShazamDsl.g:1147:3: rule__Parole__TexteAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__Parole__TexteAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getParoleAccess().getTexteAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__Group__6__Impl"


    // $ANTLR start "rule__SessionReconnaissance__Group__0"
    // InternalAfroShazamDsl.g:1156:1: rule__SessionReconnaissance__Group__0 : rule__SessionReconnaissance__Group__0__Impl rule__SessionReconnaissance__Group__1 ;
    public final void rule__SessionReconnaissance__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1160:1: ( rule__SessionReconnaissance__Group__0__Impl rule__SessionReconnaissance__Group__1 )
            // InternalAfroShazamDsl.g:1161:2: rule__SessionReconnaissance__Group__0__Impl rule__SessionReconnaissance__Group__1
            {
            pushFollow(FOLLOW_24);
            rule__SessionReconnaissance__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__0"


    // $ANTLR start "rule__SessionReconnaissance__Group__0__Impl"
    // InternalAfroShazamDsl.g:1168:1: rule__SessionReconnaissance__Group__0__Impl : ( 'session' ) ;
    public final void rule__SessionReconnaissance__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1172:1: ( ( 'session' ) )
            // InternalAfroShazamDsl.g:1173:1: ( 'session' )
            {
            // InternalAfroShazamDsl.g:1173:1: ( 'session' )
            // InternalAfroShazamDsl.g:1174:2: 'session'
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getSessionKeyword_0()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getSessionReconnaissanceAccess().getSessionKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__0__Impl"


    // $ANTLR start "rule__SessionReconnaissance__Group__1"
    // InternalAfroShazamDsl.g:1183:1: rule__SessionReconnaissance__Group__1 : rule__SessionReconnaissance__Group__1__Impl rule__SessionReconnaissance__Group__2 ;
    public final void rule__SessionReconnaissance__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1187:1: ( rule__SessionReconnaissance__Group__1__Impl rule__SessionReconnaissance__Group__2 )
            // InternalAfroShazamDsl.g:1188:2: rule__SessionReconnaissance__Group__1__Impl rule__SessionReconnaissance__Group__2
            {
            pushFollow(FOLLOW_9);
            rule__SessionReconnaissance__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__1"


    // $ANTLR start "rule__SessionReconnaissance__Group__1__Impl"
    // InternalAfroShazamDsl.g:1195:1: rule__SessionReconnaissance__Group__1__Impl : ( 'extrait' ) ;
    public final void rule__SessionReconnaissance__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1199:1: ( ( 'extrait' ) )
            // InternalAfroShazamDsl.g:1200:1: ( 'extrait' )
            {
            // InternalAfroShazamDsl.g:1200:1: ( 'extrait' )
            // InternalAfroShazamDsl.g:1201:2: 'extrait'
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getExtraitKeyword_1()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getSessionReconnaissanceAccess().getExtraitKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__1__Impl"


    // $ANTLR start "rule__SessionReconnaissance__Group__2"
    // InternalAfroShazamDsl.g:1210:1: rule__SessionReconnaissance__Group__2 : rule__SessionReconnaissance__Group__2__Impl rule__SessionReconnaissance__Group__3 ;
    public final void rule__SessionReconnaissance__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1214:1: ( rule__SessionReconnaissance__Group__2__Impl rule__SessionReconnaissance__Group__3 )
            // InternalAfroShazamDsl.g:1215:2: rule__SessionReconnaissance__Group__2__Impl rule__SessionReconnaissance__Group__3
            {
            pushFollow(FOLLOW_25);
            rule__SessionReconnaissance__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__2"


    // $ANTLR start "rule__SessionReconnaissance__Group__2__Impl"
    // InternalAfroShazamDsl.g:1222:1: rule__SessionReconnaissance__Group__2__Impl : ( ( rule__SessionReconnaissance__ExtraitAudioAssignment_2 ) ) ;
    public final void rule__SessionReconnaissance__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1226:1: ( ( ( rule__SessionReconnaissance__ExtraitAudioAssignment_2 ) ) )
            // InternalAfroShazamDsl.g:1227:1: ( ( rule__SessionReconnaissance__ExtraitAudioAssignment_2 ) )
            {
            // InternalAfroShazamDsl.g:1227:1: ( ( rule__SessionReconnaissance__ExtraitAudioAssignment_2 ) )
            // InternalAfroShazamDsl.g:1228:2: ( rule__SessionReconnaissance__ExtraitAudioAssignment_2 )
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getExtraitAudioAssignment_2()); 
            // InternalAfroShazamDsl.g:1229:2: ( rule__SessionReconnaissance__ExtraitAudioAssignment_2 )
            // InternalAfroShazamDsl.g:1229:3: rule__SessionReconnaissance__ExtraitAudioAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__ExtraitAudioAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getSessionReconnaissanceAccess().getExtraitAudioAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__2__Impl"


    // $ANTLR start "rule__SessionReconnaissance__Group__3"
    // InternalAfroShazamDsl.g:1237:1: rule__SessionReconnaissance__Group__3 : rule__SessionReconnaissance__Group__3__Impl rule__SessionReconnaissance__Group__4 ;
    public final void rule__SessionReconnaissance__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1241:1: ( rule__SessionReconnaissance__Group__3__Impl rule__SessionReconnaissance__Group__4 )
            // InternalAfroShazamDsl.g:1242:2: rule__SessionReconnaissance__Group__3__Impl rule__SessionReconnaissance__Group__4
            {
            pushFollow(FOLLOW_26);
            rule__SessionReconnaissance__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__3"


    // $ANTLR start "rule__SessionReconnaissance__Group__3__Impl"
    // InternalAfroShazamDsl.g:1249:1: rule__SessionReconnaissance__Group__3__Impl : ( 'score' ) ;
    public final void rule__SessionReconnaissance__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1253:1: ( ( 'score' ) )
            // InternalAfroShazamDsl.g:1254:1: ( 'score' )
            {
            // InternalAfroShazamDsl.g:1254:1: ( 'score' )
            // InternalAfroShazamDsl.g:1255:2: 'score'
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getScoreKeyword_3()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getSessionReconnaissanceAccess().getScoreKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__3__Impl"


    // $ANTLR start "rule__SessionReconnaissance__Group__4"
    // InternalAfroShazamDsl.g:1264:1: rule__SessionReconnaissance__Group__4 : rule__SessionReconnaissance__Group__4__Impl rule__SessionReconnaissance__Group__5 ;
    public final void rule__SessionReconnaissance__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1268:1: ( rule__SessionReconnaissance__Group__4__Impl rule__SessionReconnaissance__Group__5 )
            // InternalAfroShazamDsl.g:1269:2: rule__SessionReconnaissance__Group__4__Impl rule__SessionReconnaissance__Group__5
            {
            pushFollow(FOLLOW_27);
            rule__SessionReconnaissance__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__4"


    // $ANTLR start "rule__SessionReconnaissance__Group__4__Impl"
    // InternalAfroShazamDsl.g:1276:1: rule__SessionReconnaissance__Group__4__Impl : ( ( rule__SessionReconnaissance__ScoreConfianceAssignment_4 ) ) ;
    public final void rule__SessionReconnaissance__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1280:1: ( ( ( rule__SessionReconnaissance__ScoreConfianceAssignment_4 ) ) )
            // InternalAfroShazamDsl.g:1281:1: ( ( rule__SessionReconnaissance__ScoreConfianceAssignment_4 ) )
            {
            // InternalAfroShazamDsl.g:1281:1: ( ( rule__SessionReconnaissance__ScoreConfianceAssignment_4 ) )
            // InternalAfroShazamDsl.g:1282:2: ( rule__SessionReconnaissance__ScoreConfianceAssignment_4 )
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getScoreConfianceAssignment_4()); 
            // InternalAfroShazamDsl.g:1283:2: ( rule__SessionReconnaissance__ScoreConfianceAssignment_4 )
            // InternalAfroShazamDsl.g:1283:3: rule__SessionReconnaissance__ScoreConfianceAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__ScoreConfianceAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getSessionReconnaissanceAccess().getScoreConfianceAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__4__Impl"


    // $ANTLR start "rule__SessionReconnaissance__Group__5"
    // InternalAfroShazamDsl.g:1291:1: rule__SessionReconnaissance__Group__5 : rule__SessionReconnaissance__Group__5__Impl rule__SessionReconnaissance__Group__6 ;
    public final void rule__SessionReconnaissance__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1295:1: ( rule__SessionReconnaissance__Group__5__Impl rule__SessionReconnaissance__Group__6 )
            // InternalAfroShazamDsl.g:1296:2: rule__SessionReconnaissance__Group__5__Impl rule__SessionReconnaissance__Group__6
            {
            pushFollow(FOLLOW_9);
            rule__SessionReconnaissance__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__5"


    // $ANTLR start "rule__SessionReconnaissance__Group__5__Impl"
    // InternalAfroShazamDsl.g:1303:1: rule__SessionReconnaissance__Group__5__Impl : ( 'match' ) ;
    public final void rule__SessionReconnaissance__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1307:1: ( ( 'match' ) )
            // InternalAfroShazamDsl.g:1308:1: ( 'match' )
            {
            // InternalAfroShazamDsl.g:1308:1: ( 'match' )
            // InternalAfroShazamDsl.g:1309:2: 'match'
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getMatchKeyword_5()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getSessionReconnaissanceAccess().getMatchKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__5__Impl"


    // $ANTLR start "rule__SessionReconnaissance__Group__6"
    // InternalAfroShazamDsl.g:1318:1: rule__SessionReconnaissance__Group__6 : rule__SessionReconnaissance__Group__6__Impl ;
    public final void rule__SessionReconnaissance__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1322:1: ( rule__SessionReconnaissance__Group__6__Impl )
            // InternalAfroShazamDsl.g:1323:2: rule__SessionReconnaissance__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__6"


    // $ANTLR start "rule__SessionReconnaissance__Group__6__Impl"
    // InternalAfroShazamDsl.g:1329:1: rule__SessionReconnaissance__Group__6__Impl : ( ( rule__SessionReconnaissance__MorceauDetecteAssignment_6 ) ) ;
    public final void rule__SessionReconnaissance__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1333:1: ( ( ( rule__SessionReconnaissance__MorceauDetecteAssignment_6 ) ) )
            // InternalAfroShazamDsl.g:1334:1: ( ( rule__SessionReconnaissance__MorceauDetecteAssignment_6 ) )
            {
            // InternalAfroShazamDsl.g:1334:1: ( ( rule__SessionReconnaissance__MorceauDetecteAssignment_6 ) )
            // InternalAfroShazamDsl.g:1335:2: ( rule__SessionReconnaissance__MorceauDetecteAssignment_6 )
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getMorceauDetecteAssignment_6()); 
            // InternalAfroShazamDsl.g:1336:2: ( rule__SessionReconnaissance__MorceauDetecteAssignment_6 )
            // InternalAfroShazamDsl.g:1336:3: rule__SessionReconnaissance__MorceauDetecteAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__SessionReconnaissance__MorceauDetecteAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getSessionReconnaissanceAccess().getMorceauDetecteAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__Group__6__Impl"


    // $ANTLR start "rule__Plateforme__ArtistesAssignment_3"
    // InternalAfroShazamDsl.g:1345:1: rule__Plateforme__ArtistesAssignment_3 : ( ruleArtiste ) ;
    public final void rule__Plateforme__ArtistesAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1349:1: ( ( ruleArtiste ) )
            // InternalAfroShazamDsl.g:1350:2: ( ruleArtiste )
            {
            // InternalAfroShazamDsl.g:1350:2: ( ruleArtiste )
            // InternalAfroShazamDsl.g:1351:3: ruleArtiste
            {
             before(grammarAccess.getPlateformeAccess().getArtistesArtisteParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleArtiste();

            state._fsp--;

             after(grammarAccess.getPlateformeAccess().getArtistesArtisteParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__ArtistesAssignment_3"


    // $ANTLR start "rule__Plateforme__MorceauxAssignment_4"
    // InternalAfroShazamDsl.g:1360:1: rule__Plateforme__MorceauxAssignment_4 : ( ruleMorceau ) ;
    public final void rule__Plateforme__MorceauxAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1364:1: ( ( ruleMorceau ) )
            // InternalAfroShazamDsl.g:1365:2: ( ruleMorceau )
            {
            // InternalAfroShazamDsl.g:1365:2: ( ruleMorceau )
            // InternalAfroShazamDsl.g:1366:3: ruleMorceau
            {
             before(grammarAccess.getPlateformeAccess().getMorceauxMorceauParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleMorceau();

            state._fsp--;

             after(grammarAccess.getPlateformeAccess().getMorceauxMorceauParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__MorceauxAssignment_4"


    // $ANTLR start "rule__Plateforme__SessionsAssignment_5"
    // InternalAfroShazamDsl.g:1375:1: rule__Plateforme__SessionsAssignment_5 : ( ruleSessionReconnaissance ) ;
    public final void rule__Plateforme__SessionsAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1379:1: ( ( ruleSessionReconnaissance ) )
            // InternalAfroShazamDsl.g:1380:2: ( ruleSessionReconnaissance )
            {
            // InternalAfroShazamDsl.g:1380:2: ( ruleSessionReconnaissance )
            // InternalAfroShazamDsl.g:1381:3: ruleSessionReconnaissance
            {
             before(grammarAccess.getPlateformeAccess().getSessionsSessionReconnaissanceParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleSessionReconnaissance();

            state._fsp--;

             after(grammarAccess.getPlateformeAccess().getSessionsSessionReconnaissanceParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Plateforme__SessionsAssignment_5"


    // $ANTLR start "rule__Artiste__NomAssignment_1"
    // InternalAfroShazamDsl.g:1390:1: rule__Artiste__NomAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Artiste__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1394:1: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1395:2: ( RULE_STRING )
            {
            // InternalAfroShazamDsl.g:1395:2: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1396:3: RULE_STRING
            {
             before(grammarAccess.getArtisteAccess().getNomSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArtisteAccess().getNomSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__NomAssignment_1"


    // $ANTLR start "rule__Artiste__PaysOrigineAssignment_3"
    // InternalAfroShazamDsl.g:1405:1: rule__Artiste__PaysOrigineAssignment_3 : ( RULE_STRING ) ;
    public final void rule__Artiste__PaysOrigineAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1409:1: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1410:2: ( RULE_STRING )
            {
            // InternalAfroShazamDsl.g:1410:2: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1411:3: RULE_STRING
            {
             before(grammarAccess.getArtisteAccess().getPaysOrigineSTRINGTerminalRuleCall_3_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArtisteAccess().getPaysOrigineSTRINGTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Artiste__PaysOrigineAssignment_3"


    // $ANTLR start "rule__Morceau__TitreAssignment_1"
    // InternalAfroShazamDsl.g:1420:1: rule__Morceau__TitreAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Morceau__TitreAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1424:1: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1425:2: ( RULE_STRING )
            {
            // InternalAfroShazamDsl.g:1425:2: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1426:3: RULE_STRING
            {
             before(grammarAccess.getMorceauAccess().getTitreSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getTitreSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__TitreAssignment_1"


    // $ANTLR start "rule__Morceau__GenreAssignment_3"
    // InternalAfroShazamDsl.g:1435:1: rule__Morceau__GenreAssignment_3 : ( ruleGenreAfricain ) ;
    public final void rule__Morceau__GenreAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1439:1: ( ( ruleGenreAfricain ) )
            // InternalAfroShazamDsl.g:1440:2: ( ruleGenreAfricain )
            {
            // InternalAfroShazamDsl.g:1440:2: ( ruleGenreAfricain )
            // InternalAfroShazamDsl.g:1441:3: ruleGenreAfricain
            {
             before(grammarAccess.getMorceauAccess().getGenreGenreAfricainEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleGenreAfricain();

            state._fsp--;

             after(grammarAccess.getMorceauAccess().getGenreGenreAfricainEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__GenreAssignment_3"


    // $ANTLR start "rule__Morceau__DureeSecondesAssignment_5"
    // InternalAfroShazamDsl.g:1450:1: rule__Morceau__DureeSecondesAssignment_5 : ( RULE_INT ) ;
    public final void rule__Morceau__DureeSecondesAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1454:1: ( ( RULE_INT ) )
            // InternalAfroShazamDsl.g:1455:2: ( RULE_INT )
            {
            // InternalAfroShazamDsl.g:1455:2: ( RULE_INT )
            // InternalAfroShazamDsl.g:1456:3: RULE_INT
            {
             before(grammarAccess.getMorceauAccess().getDureeSecondesINTTerminalRuleCall_5_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getDureeSecondesINTTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__DureeSecondesAssignment_5"


    // $ANTLR start "rule__Morceau__EmpreinteAudioAssignment_7"
    // InternalAfroShazamDsl.g:1465:1: rule__Morceau__EmpreinteAudioAssignment_7 : ( RULE_STRING ) ;
    public final void rule__Morceau__EmpreinteAudioAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1469:1: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1470:2: ( RULE_STRING )
            {
            // InternalAfroShazamDsl.g:1470:2: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1471:3: RULE_STRING
            {
             before(grammarAccess.getMorceauAccess().getEmpreinteAudioSTRINGTerminalRuleCall_7_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getEmpreinteAudioSTRINGTerminalRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__EmpreinteAudioAssignment_7"


    // $ANTLR start "rule__Morceau__InterpretesAssignment_9"
    // InternalAfroShazamDsl.g:1480:1: rule__Morceau__InterpretesAssignment_9 : ( ( RULE_STRING ) ) ;
    public final void rule__Morceau__InterpretesAssignment_9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1484:1: ( ( ( RULE_STRING ) ) )
            // InternalAfroShazamDsl.g:1485:2: ( ( RULE_STRING ) )
            {
            // InternalAfroShazamDsl.g:1485:2: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1486:3: ( RULE_STRING )
            {
             before(grammarAccess.getMorceauAccess().getInterpretesArtisteCrossReference_9_0()); 
            // InternalAfroShazamDsl.g:1487:3: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1488:4: RULE_STRING
            {
             before(grammarAccess.getMorceauAccess().getInterpretesArtisteSTRINGTerminalRuleCall_9_0_1()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getInterpretesArtisteSTRINGTerminalRuleCall_9_0_1()); 

            }

             after(grammarAccess.getMorceauAccess().getInterpretesArtisteCrossReference_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__InterpretesAssignment_9"


    // $ANTLR start "rule__Morceau__InterpretesAssignment_10_1"
    // InternalAfroShazamDsl.g:1499:1: rule__Morceau__InterpretesAssignment_10_1 : ( ( RULE_STRING ) ) ;
    public final void rule__Morceau__InterpretesAssignment_10_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1503:1: ( ( ( RULE_STRING ) ) )
            // InternalAfroShazamDsl.g:1504:2: ( ( RULE_STRING ) )
            {
            // InternalAfroShazamDsl.g:1504:2: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1505:3: ( RULE_STRING )
            {
             before(grammarAccess.getMorceauAccess().getInterpretesArtisteCrossReference_10_1_0()); 
            // InternalAfroShazamDsl.g:1506:3: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1507:4: RULE_STRING
            {
             before(grammarAccess.getMorceauAccess().getInterpretesArtisteSTRINGTerminalRuleCall_10_1_0_1()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getMorceauAccess().getInterpretesArtisteSTRINGTerminalRuleCall_10_1_0_1()); 

            }

             after(grammarAccess.getMorceauAccess().getInterpretesArtisteCrossReference_10_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__InterpretesAssignment_10_1"


    // $ANTLR start "rule__Morceau__ParolesAssignment_12"
    // InternalAfroShazamDsl.g:1518:1: rule__Morceau__ParolesAssignment_12 : ( ruleParole ) ;
    public final void rule__Morceau__ParolesAssignment_12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1522:1: ( ( ruleParole ) )
            // InternalAfroShazamDsl.g:1523:2: ( ruleParole )
            {
            // InternalAfroShazamDsl.g:1523:2: ( ruleParole )
            // InternalAfroShazamDsl.g:1524:3: ruleParole
            {
             before(grammarAccess.getMorceauAccess().getParolesParoleParserRuleCall_12_0()); 
            pushFollow(FOLLOW_2);
            ruleParole();

            state._fsp--;

             after(grammarAccess.getMorceauAccess().getParolesParoleParserRuleCall_12_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Morceau__ParolesAssignment_12"


    // $ANTLR start "rule__Parole__LangueAssignment_2"
    // InternalAfroShazamDsl.g:1533:1: rule__Parole__LangueAssignment_2 : ( RULE_STRING ) ;
    public final void rule__Parole__LangueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1537:1: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1538:2: ( RULE_STRING )
            {
            // InternalAfroShazamDsl.g:1538:2: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1539:3: RULE_STRING
            {
             before(grammarAccess.getParoleAccess().getLangueSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getParoleAccess().getLangueSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__LangueAssignment_2"


    // $ANTLR start "rule__Parole__SecondeDebutAssignment_4"
    // InternalAfroShazamDsl.g:1548:1: rule__Parole__SecondeDebutAssignment_4 : ( RULE_INT ) ;
    public final void rule__Parole__SecondeDebutAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1552:1: ( ( RULE_INT ) )
            // InternalAfroShazamDsl.g:1553:2: ( RULE_INT )
            {
            // InternalAfroShazamDsl.g:1553:2: ( RULE_INT )
            // InternalAfroShazamDsl.g:1554:3: RULE_INT
            {
             before(grammarAccess.getParoleAccess().getSecondeDebutINTTerminalRuleCall_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getParoleAccess().getSecondeDebutINTTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__SecondeDebutAssignment_4"


    // $ANTLR start "rule__Parole__TexteAssignment_6"
    // InternalAfroShazamDsl.g:1563:1: rule__Parole__TexteAssignment_6 : ( RULE_STRING ) ;
    public final void rule__Parole__TexteAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1567:1: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1568:2: ( RULE_STRING )
            {
            // InternalAfroShazamDsl.g:1568:2: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1569:3: RULE_STRING
            {
             before(grammarAccess.getParoleAccess().getTexteSTRINGTerminalRuleCall_6_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getParoleAccess().getTexteSTRINGTerminalRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Parole__TexteAssignment_6"


    // $ANTLR start "rule__SessionReconnaissance__ExtraitAudioAssignment_2"
    // InternalAfroShazamDsl.g:1578:1: rule__SessionReconnaissance__ExtraitAudioAssignment_2 : ( RULE_STRING ) ;
    public final void rule__SessionReconnaissance__ExtraitAudioAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1582:1: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1583:2: ( RULE_STRING )
            {
            // InternalAfroShazamDsl.g:1583:2: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1584:3: RULE_STRING
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getExtraitAudioSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getSessionReconnaissanceAccess().getExtraitAudioSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__ExtraitAudioAssignment_2"


    // $ANTLR start "rule__SessionReconnaissance__ScoreConfianceAssignment_4"
    // InternalAfroShazamDsl.g:1593:1: rule__SessionReconnaissance__ScoreConfianceAssignment_4 : ( RULE_SCORE ) ;
    public final void rule__SessionReconnaissance__ScoreConfianceAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1597:1: ( ( RULE_SCORE ) )
            // InternalAfroShazamDsl.g:1598:2: ( RULE_SCORE )
            {
            // InternalAfroShazamDsl.g:1598:2: ( RULE_SCORE )
            // InternalAfroShazamDsl.g:1599:3: RULE_SCORE
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getScoreConfianceSCORETerminalRuleCall_4_0()); 
            match(input,RULE_SCORE,FOLLOW_2); 
             after(grammarAccess.getSessionReconnaissanceAccess().getScoreConfianceSCORETerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__ScoreConfianceAssignment_4"


    // $ANTLR start "rule__SessionReconnaissance__MorceauDetecteAssignment_6"
    // InternalAfroShazamDsl.g:1608:1: rule__SessionReconnaissance__MorceauDetecteAssignment_6 : ( ( RULE_STRING ) ) ;
    public final void rule__SessionReconnaissance__MorceauDetecteAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalAfroShazamDsl.g:1612:1: ( ( ( RULE_STRING ) ) )
            // InternalAfroShazamDsl.g:1613:2: ( ( RULE_STRING ) )
            {
            // InternalAfroShazamDsl.g:1613:2: ( ( RULE_STRING ) )
            // InternalAfroShazamDsl.g:1614:3: ( RULE_STRING )
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getMorceauDetecteMorceauCrossReference_6_0()); 
            // InternalAfroShazamDsl.g:1615:3: ( RULE_STRING )
            // InternalAfroShazamDsl.g:1616:4: RULE_STRING
            {
             before(grammarAccess.getSessionReconnaissanceAccess().getMorceauDetecteMorceauSTRINGTerminalRuleCall_6_0_1()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getSessionReconnaissanceAccess().getMorceauDetecteMorceauSTRINGTerminalRuleCall_6_0_1()); 

            }

             after(grammarAccess.getSessionReconnaissanceAccess().getMorceauDetecteMorceauCrossReference_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SessionReconnaissance__MorceauDetecteAssignment_6"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000200B00000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000200002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000800002L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000200000002L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x000000000003F000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000010080000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000010000002L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000020100000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000020000002L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000001000000000L});

}