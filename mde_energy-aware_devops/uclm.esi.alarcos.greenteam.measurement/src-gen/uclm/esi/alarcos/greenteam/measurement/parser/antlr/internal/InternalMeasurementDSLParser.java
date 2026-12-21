package uclm.esi.alarcos.greenteam.measurement.parser.antlr.internal;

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
import uclm.esi.alarcos.greenteam.measurement.services.MeasurementDSLGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalMeasurementDSLParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'platform'", "':'", "'improvement'", "'GitHub'", "'GitLab'", "'BitBucket'", "'Bamboo'", "'CircleCI'", "'Azure'", "'measurement'", "'which'", "'approach'", "'software'", "'hardware'", "'tool'", "'perf'", "'config'", "'IntelPowerGadget'", "'RAPL'", "'nvidiaSmi'", "'LIKWID'", "'PCM'", "'EET'", "','", "'events'", "'interval'", "'firstValidValue'", "'lastValidValue'", "'components'", "'domains'", "'gpuMetrics'", "'counters'", "'how'", "'repetitions'", "'baseline'", "'what'", "'jobs'", "'stages'", "'stage'", "'job'", "'steps'", "'refactoring'", "'rules'", "'target'", "'path'", "'excludePaths'", "'recursive'", "'rule'", "'true'", "'false'", "'power/energy-cores/'", "'power/energy-gpu/'", "'power/energy-pkg/'", "'power/energy-psys/'", "'power/energy-ram/'", "'hdd'", "'graphicsCard'", "'process'", "'monitor'", "'dut'", "'cpuUsage'", "'ramUsage'", "'package'", "'cores'", "'dram'", "'psys'", "'gpuPower'", "'gpuUtilization'", "'powerCores'", "'powerPkg'", "'powerRam'", "'cpuCycles'", "'packageEnergy'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__59=59;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__55=55;
    public static final int T__12=12;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__57=57;
    public static final int T__14=14;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=4;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__66=66;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__67=67;
    public static final int T__24=24;
    public static final int T__68=68;
    public static final int T__25=25;
    public static final int T__69=69;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__20=20;
    public static final int T__64=64;
    public static final int T__21=21;
    public static final int T__65=65;
    public static final int T__70=70;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__77=77;
    public static final int T__34=34;
    public static final int T__78=78;
    public static final int T__35=35;
    public static final int T__79=79;
    public static final int T__36=36;
    public static final int T__73=73;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__74=74;
    public static final int T__31=31;
    public static final int T__75=75;
    public static final int T__32=32;
    public static final int T__76=76;
    public static final int T__80=80;
    public static final int T__81=81;
    public static final int T__82=82;
    public static final int T__83=83;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalMeasurementDSLParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalMeasurementDSLParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalMeasurementDSLParser.tokenNames; }
    public String getGrammarFileName() { return "InternalMeasurementDSL.g"; }



     	private MeasurementDSLGrammarAccess grammarAccess;

        public InternalMeasurementDSLParser(TokenStream input, MeasurementDSLGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Improvement";
       	}

       	@Override
       	protected MeasurementDSLGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleImprovement"
    // InternalMeasurementDSL.g:65:1: entryRuleImprovement returns [EObject current=null] : iv_ruleImprovement= ruleImprovement EOF ;
    public final EObject entryRuleImprovement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleImprovement = null;


        try {
            // InternalMeasurementDSL.g:65:52: (iv_ruleImprovement= ruleImprovement EOF )
            // InternalMeasurementDSL.g:66:2: iv_ruleImprovement= ruleImprovement EOF
            {
             newCompositeNode(grammarAccess.getImprovementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleImprovement=ruleImprovement();

            state._fsp--;

             current =iv_ruleImprovement; 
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
    // $ANTLR end "entryRuleImprovement"


    // $ANTLR start "ruleImprovement"
    // InternalMeasurementDSL.g:72:1: ruleImprovement returns [EObject current=null] : (otherlv_0= 'platform' otherlv_1= ':' ( (lv_platform_2_0= rulePlatform ) ) otherlv_3= 'improvement' otherlv_4= ':' ( (lv_measurement_5_0= ruleMeasurement ) ) ( (lv_refactoring_6_0= ruleRefactoring ) )? ) ;
    public final EObject ruleImprovement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        AntlrDatatypeRuleToken lv_platform_2_0 = null;

        EObject lv_measurement_5_0 = null;

        EObject lv_refactoring_6_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:78:2: ( (otherlv_0= 'platform' otherlv_1= ':' ( (lv_platform_2_0= rulePlatform ) ) otherlv_3= 'improvement' otherlv_4= ':' ( (lv_measurement_5_0= ruleMeasurement ) ) ( (lv_refactoring_6_0= ruleRefactoring ) )? ) )
            // InternalMeasurementDSL.g:79:2: (otherlv_0= 'platform' otherlv_1= ':' ( (lv_platform_2_0= rulePlatform ) ) otherlv_3= 'improvement' otherlv_4= ':' ( (lv_measurement_5_0= ruleMeasurement ) ) ( (lv_refactoring_6_0= ruleRefactoring ) )? )
            {
            // InternalMeasurementDSL.g:79:2: (otherlv_0= 'platform' otherlv_1= ':' ( (lv_platform_2_0= rulePlatform ) ) otherlv_3= 'improvement' otherlv_4= ':' ( (lv_measurement_5_0= ruleMeasurement ) ) ( (lv_refactoring_6_0= ruleRefactoring ) )? )
            // InternalMeasurementDSL.g:80:3: otherlv_0= 'platform' otherlv_1= ':' ( (lv_platform_2_0= rulePlatform ) ) otherlv_3= 'improvement' otherlv_4= ':' ( (lv_measurement_5_0= ruleMeasurement ) ) ( (lv_refactoring_6_0= ruleRefactoring ) )?
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getImprovementAccess().getPlatformKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_4); 

            			newLeafNode(otherlv_1, grammarAccess.getImprovementAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:88:3: ( (lv_platform_2_0= rulePlatform ) )
            // InternalMeasurementDSL.g:89:4: (lv_platform_2_0= rulePlatform )
            {
            // InternalMeasurementDSL.g:89:4: (lv_platform_2_0= rulePlatform )
            // InternalMeasurementDSL.g:90:5: lv_platform_2_0= rulePlatform
            {

            					newCompositeNode(grammarAccess.getImprovementAccess().getPlatformPlatformParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_5);
            lv_platform_2_0=rulePlatform();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getImprovementRule());
            					}
            					set(
            						current,
            						"platform",
            						lv_platform_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Platform");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,13,FOLLOW_3); 

            			newLeafNode(otherlv_3, grammarAccess.getImprovementAccess().getImprovementKeyword_3());
            		
            otherlv_4=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_4, grammarAccess.getImprovementAccess().getColonKeyword_4());
            		
            // InternalMeasurementDSL.g:115:3: ( (lv_measurement_5_0= ruleMeasurement ) )
            // InternalMeasurementDSL.g:116:4: (lv_measurement_5_0= ruleMeasurement )
            {
            // InternalMeasurementDSL.g:116:4: (lv_measurement_5_0= ruleMeasurement )
            // InternalMeasurementDSL.g:117:5: lv_measurement_5_0= ruleMeasurement
            {

            					newCompositeNode(grammarAccess.getImprovementAccess().getMeasurementMeasurementParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_7);
            lv_measurement_5_0=ruleMeasurement();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getImprovementRule());
            					}
            					set(
            						current,
            						"measurement",
            						lv_measurement_5_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Measurement");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:134:3: ( (lv_refactoring_6_0= ruleRefactoring ) )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==52) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // InternalMeasurementDSL.g:135:4: (lv_refactoring_6_0= ruleRefactoring )
                    {
                    // InternalMeasurementDSL.g:135:4: (lv_refactoring_6_0= ruleRefactoring )
                    // InternalMeasurementDSL.g:136:5: lv_refactoring_6_0= ruleRefactoring
                    {

                    					newCompositeNode(grammarAccess.getImprovementAccess().getRefactoringRefactoringParserRuleCall_6_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_refactoring_6_0=ruleRefactoring();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getImprovementRule());
                    					}
                    					set(
                    						current,
                    						"refactoring",
                    						lv_refactoring_6_0,
                    						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Refactoring");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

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
    // $ANTLR end "ruleImprovement"


    // $ANTLR start "entryRulePlatform"
    // InternalMeasurementDSL.g:157:1: entryRulePlatform returns [String current=null] : iv_rulePlatform= rulePlatform EOF ;
    public final String entryRulePlatform() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_rulePlatform = null;


        try {
            // InternalMeasurementDSL.g:157:48: (iv_rulePlatform= rulePlatform EOF )
            // InternalMeasurementDSL.g:158:2: iv_rulePlatform= rulePlatform EOF
            {
             newCompositeNode(grammarAccess.getPlatformRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePlatform=rulePlatform();

            state._fsp--;

             current =iv_rulePlatform.getText(); 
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
    // $ANTLR end "entryRulePlatform"


    // $ANTLR start "rulePlatform"
    // InternalMeasurementDSL.g:164:1: rulePlatform returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'GitHub' | kw= 'GitLab' | kw= 'BitBucket' | kw= 'Bamboo' | kw= 'CircleCI' | kw= 'Azure' ) ;
    public final AntlrDatatypeRuleToken rulePlatform() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:170:2: ( (kw= 'GitHub' | kw= 'GitLab' | kw= 'BitBucket' | kw= 'Bamboo' | kw= 'CircleCI' | kw= 'Azure' ) )
            // InternalMeasurementDSL.g:171:2: (kw= 'GitHub' | kw= 'GitLab' | kw= 'BitBucket' | kw= 'Bamboo' | kw= 'CircleCI' | kw= 'Azure' )
            {
            // InternalMeasurementDSL.g:171:2: (kw= 'GitHub' | kw= 'GitLab' | kw= 'BitBucket' | kw= 'Bamboo' | kw= 'CircleCI' | kw= 'Azure' )
            int alt2=6;
            switch ( input.LA(1) ) {
            case 14:
                {
                alt2=1;
                }
                break;
            case 15:
                {
                alt2=2;
                }
                break;
            case 16:
                {
                alt2=3;
                }
                break;
            case 17:
                {
                alt2=4;
                }
                break;
            case 18:
                {
                alt2=5;
                }
                break;
            case 19:
                {
                alt2=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalMeasurementDSL.g:172:3: kw= 'GitHub'
                    {
                    kw=(Token)match(input,14,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getPlatformAccess().getGitHubKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:178:3: kw= 'GitLab'
                    {
                    kw=(Token)match(input,15,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getPlatformAccess().getGitLabKeyword_1());
                    		

                    }
                    break;
                case 3 :
                    // InternalMeasurementDSL.g:184:3: kw= 'BitBucket'
                    {
                    kw=(Token)match(input,16,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getPlatformAccess().getBitBucketKeyword_2());
                    		

                    }
                    break;
                case 4 :
                    // InternalMeasurementDSL.g:190:3: kw= 'Bamboo'
                    {
                    kw=(Token)match(input,17,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getPlatformAccess().getBambooKeyword_3());
                    		

                    }
                    break;
                case 5 :
                    // InternalMeasurementDSL.g:196:3: kw= 'CircleCI'
                    {
                    kw=(Token)match(input,18,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getPlatformAccess().getCircleCIKeyword_4());
                    		

                    }
                    break;
                case 6 :
                    // InternalMeasurementDSL.g:202:3: kw= 'Azure'
                    {
                    kw=(Token)match(input,19,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getPlatformAccess().getAzureKeyword_5());
                    		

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
    // $ANTLR end "rulePlatform"


    // $ANTLR start "entryRuleMeasurement"
    // InternalMeasurementDSL.g:211:1: entryRuleMeasurement returns [EObject current=null] : iv_ruleMeasurement= ruleMeasurement EOF ;
    public final EObject entryRuleMeasurement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMeasurement = null;


        try {
            // InternalMeasurementDSL.g:211:52: (iv_ruleMeasurement= ruleMeasurement EOF )
            // InternalMeasurementDSL.g:212:2: iv_ruleMeasurement= ruleMeasurement EOF
            {
             newCompositeNode(grammarAccess.getMeasurementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMeasurement=ruleMeasurement();

            state._fsp--;

             current =iv_ruleMeasurement; 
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
    // $ANTLR end "entryRuleMeasurement"


    // $ANTLR start "ruleMeasurement"
    // InternalMeasurementDSL.g:218:1: ruleMeasurement returns [EObject current=null] : (otherlv_0= 'measurement' otherlv_1= ':' ( (lv_which_2_0= ruleWhich ) ) ( (lv_how_3_0= ruleHow ) ) ( (lv_what_4_0= ruleWhat ) ) ) ;
    public final EObject ruleMeasurement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        EObject lv_which_2_0 = null;

        EObject lv_how_3_0 = null;

        EObject lv_what_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:224:2: ( (otherlv_0= 'measurement' otherlv_1= ':' ( (lv_which_2_0= ruleWhich ) ) ( (lv_how_3_0= ruleHow ) ) ( (lv_what_4_0= ruleWhat ) ) ) )
            // InternalMeasurementDSL.g:225:2: (otherlv_0= 'measurement' otherlv_1= ':' ( (lv_which_2_0= ruleWhich ) ) ( (lv_how_3_0= ruleHow ) ) ( (lv_what_4_0= ruleWhat ) ) )
            {
            // InternalMeasurementDSL.g:225:2: (otherlv_0= 'measurement' otherlv_1= ':' ( (lv_which_2_0= ruleWhich ) ) ( (lv_how_3_0= ruleHow ) ) ( (lv_what_4_0= ruleWhat ) ) )
            // InternalMeasurementDSL.g:226:3: otherlv_0= 'measurement' otherlv_1= ':' ( (lv_which_2_0= ruleWhich ) ) ( (lv_how_3_0= ruleHow ) ) ( (lv_what_4_0= ruleWhat ) )
            {
            otherlv_0=(Token)match(input,20,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getMeasurementAccess().getMeasurementKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getMeasurementAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:234:3: ( (lv_which_2_0= ruleWhich ) )
            // InternalMeasurementDSL.g:235:4: (lv_which_2_0= ruleWhich )
            {
            // InternalMeasurementDSL.g:235:4: (lv_which_2_0= ruleWhich )
            // InternalMeasurementDSL.g:236:5: lv_which_2_0= ruleWhich
            {

            					newCompositeNode(grammarAccess.getMeasurementAccess().getWhichWhichParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_9);
            lv_which_2_0=ruleWhich();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getMeasurementRule());
            					}
            					set(
            						current,
            						"which",
            						lv_which_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Which");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:253:3: ( (lv_how_3_0= ruleHow ) )
            // InternalMeasurementDSL.g:254:4: (lv_how_3_0= ruleHow )
            {
            // InternalMeasurementDSL.g:254:4: (lv_how_3_0= ruleHow )
            // InternalMeasurementDSL.g:255:5: lv_how_3_0= ruleHow
            {

            					newCompositeNode(grammarAccess.getMeasurementAccess().getHowHowParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_10);
            lv_how_3_0=ruleHow();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getMeasurementRule());
            					}
            					set(
            						current,
            						"how",
            						lv_how_3_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.How");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:272:3: ( (lv_what_4_0= ruleWhat ) )
            // InternalMeasurementDSL.g:273:4: (lv_what_4_0= ruleWhat )
            {
            // InternalMeasurementDSL.g:273:4: (lv_what_4_0= ruleWhat )
            // InternalMeasurementDSL.g:274:5: lv_what_4_0= ruleWhat
            {

            					newCompositeNode(grammarAccess.getMeasurementAccess().getWhatWhatParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_2);
            lv_what_4_0=ruleWhat();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getMeasurementRule());
            					}
            					set(
            						current,
            						"what",
            						lv_what_4_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.What");
            					afterParserOrEnumRuleCall();
            				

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
    // $ANTLR end "ruleMeasurement"


    // $ANTLR start "entryRuleWhich"
    // InternalMeasurementDSL.g:295:1: entryRuleWhich returns [EObject current=null] : iv_ruleWhich= ruleWhich EOF ;
    public final EObject entryRuleWhich() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWhich = null;


        try {
            // InternalMeasurementDSL.g:295:46: (iv_ruleWhich= ruleWhich EOF )
            // InternalMeasurementDSL.g:296:2: iv_ruleWhich= ruleWhich EOF
            {
             newCompositeNode(grammarAccess.getWhichRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWhich=ruleWhich();

            state._fsp--;

             current =iv_ruleWhich; 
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
    // $ANTLR end "entryRuleWhich"


    // $ANTLR start "ruleWhich"
    // InternalMeasurementDSL.g:302:1: ruleWhich returns [EObject current=null] : (otherlv_0= 'which' otherlv_1= ':' ( (lv_approach_2_0= ruleApproach ) ) ) ;
    public final EObject ruleWhich() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        EObject lv_approach_2_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:308:2: ( (otherlv_0= 'which' otherlv_1= ':' ( (lv_approach_2_0= ruleApproach ) ) ) )
            // InternalMeasurementDSL.g:309:2: (otherlv_0= 'which' otherlv_1= ':' ( (lv_approach_2_0= ruleApproach ) ) )
            {
            // InternalMeasurementDSL.g:309:2: (otherlv_0= 'which' otherlv_1= ':' ( (lv_approach_2_0= ruleApproach ) ) )
            // InternalMeasurementDSL.g:310:3: otherlv_0= 'which' otherlv_1= ':' ( (lv_approach_2_0= ruleApproach ) )
            {
            otherlv_0=(Token)match(input,21,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getWhichAccess().getWhichKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_11); 

            			newLeafNode(otherlv_1, grammarAccess.getWhichAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:318:3: ( (lv_approach_2_0= ruleApproach ) )
            // InternalMeasurementDSL.g:319:4: (lv_approach_2_0= ruleApproach )
            {
            // InternalMeasurementDSL.g:319:4: (lv_approach_2_0= ruleApproach )
            // InternalMeasurementDSL.g:320:5: lv_approach_2_0= ruleApproach
            {

            					newCompositeNode(grammarAccess.getWhichAccess().getApproachApproachParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_approach_2_0=ruleApproach();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getWhichRule());
            					}
            					set(
            						current,
            						"approach",
            						lv_approach_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Approach");
            					afterParserOrEnumRuleCall();
            				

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
    // $ANTLR end "ruleWhich"


    // $ANTLR start "entryRuleApproach"
    // InternalMeasurementDSL.g:341:1: entryRuleApproach returns [EObject current=null] : iv_ruleApproach= ruleApproach EOF ;
    public final EObject entryRuleApproach() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleApproach = null;


        try {
            // InternalMeasurementDSL.g:341:49: (iv_ruleApproach= ruleApproach EOF )
            // InternalMeasurementDSL.g:342:2: iv_ruleApproach= ruleApproach EOF
            {
             newCompositeNode(grammarAccess.getApproachRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleApproach=ruleApproach();

            state._fsp--;

             current =iv_ruleApproach; 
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
    // $ANTLR end "entryRuleApproach"


    // $ANTLR start "ruleApproach"
    // InternalMeasurementDSL.g:348:1: ruleApproach returns [EObject current=null] : (this_SoftwareApproach_0= ruleSoftwareApproach | this_HardwareApproach_1= ruleHardwareApproach ) ;
    public final EObject ruleApproach() throws RecognitionException {
        EObject current = null;

        EObject this_SoftwareApproach_0 = null;

        EObject this_HardwareApproach_1 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:354:2: ( (this_SoftwareApproach_0= ruleSoftwareApproach | this_HardwareApproach_1= ruleHardwareApproach ) )
            // InternalMeasurementDSL.g:355:2: (this_SoftwareApproach_0= ruleSoftwareApproach | this_HardwareApproach_1= ruleHardwareApproach )
            {
            // InternalMeasurementDSL.g:355:2: (this_SoftwareApproach_0= ruleSoftwareApproach | this_HardwareApproach_1= ruleHardwareApproach )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==22) ) {
                int LA3_1 = input.LA(2);

                if ( (LA3_1==12) ) {
                    int LA3_2 = input.LA(3);

                    if ( (LA3_2==23) ) {
                        alt3=1;
                    }
                    else if ( (LA3_2==24) ) {
                        alt3=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 3, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 3, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalMeasurementDSL.g:356:3: this_SoftwareApproach_0= ruleSoftwareApproach
                    {

                    			newCompositeNode(grammarAccess.getApproachAccess().getSoftwareApproachParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_SoftwareApproach_0=ruleSoftwareApproach();

                    state._fsp--;


                    			current = this_SoftwareApproach_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:365:3: this_HardwareApproach_1= ruleHardwareApproach
                    {

                    			newCompositeNode(grammarAccess.getApproachAccess().getHardwareApproachParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_HardwareApproach_1=ruleHardwareApproach();

                    state._fsp--;


                    			current = this_HardwareApproach_1;
                    			afterParserOrEnumRuleCall();
                    		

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
    // $ANTLR end "ruleApproach"


    // $ANTLR start "entryRuleSoftwareApproach"
    // InternalMeasurementDSL.g:377:1: entryRuleSoftwareApproach returns [EObject current=null] : iv_ruleSoftwareApproach= ruleSoftwareApproach EOF ;
    public final EObject entryRuleSoftwareApproach() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSoftwareApproach = null;


        try {
            // InternalMeasurementDSL.g:377:57: (iv_ruleSoftwareApproach= ruleSoftwareApproach EOF )
            // InternalMeasurementDSL.g:378:2: iv_ruleSoftwareApproach= ruleSoftwareApproach EOF
            {
             newCompositeNode(grammarAccess.getSoftwareApproachRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSoftwareApproach=ruleSoftwareApproach();

            state._fsp--;

             current =iv_ruleSoftwareApproach; 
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
    // $ANTLR end "entryRuleSoftwareApproach"


    // $ANTLR start "ruleSoftwareApproach"
    // InternalMeasurementDSL.g:384:1: ruleSoftwareApproach returns [EObject current=null] : (otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'software' ( ( (lv_tool_3_0= ruleSoftwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) ) ) ;
    public final EObject ruleSoftwareApproach() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        EObject lv_tool_3_0 = null;

        EObject lv_otherTool_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:390:2: ( (otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'software' ( ( (lv_tool_3_0= ruleSoftwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) ) ) )
            // InternalMeasurementDSL.g:391:2: (otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'software' ( ( (lv_tool_3_0= ruleSoftwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) ) )
            {
            // InternalMeasurementDSL.g:391:2: (otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'software' ( ( (lv_tool_3_0= ruleSoftwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) ) )
            // InternalMeasurementDSL.g:392:3: otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'software' ( ( (lv_tool_3_0= ruleSoftwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) )
            {
            otherlv_0=(Token)match(input,22,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getSoftwareApproachAccess().getApproachKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_12); 

            			newLeafNode(otherlv_1, grammarAccess.getSoftwareApproachAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,23,FOLLOW_13); 

            			newLeafNode(otherlv_2, grammarAccess.getSoftwareApproachAccess().getSoftwareKeyword_2());
            		
            // InternalMeasurementDSL.g:404:3: ( ( (lv_tool_3_0= ruleSoftwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) )
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==25) ) {
                int LA4_1 = input.LA(2);

                if ( (LA4_1==12) ) {
                    int LA4_2 = input.LA(3);

                    if ( (LA4_2==26||(LA4_2>=28 && LA4_2<=32)) ) {
                        alt4=1;
                    }
                    else if ( (LA4_2==RULE_ID) ) {
                        alt4=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 4, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 4, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }
            switch (alt4) {
                case 1 :
                    // InternalMeasurementDSL.g:405:4: ( (lv_tool_3_0= ruleSoftwareTool ) )
                    {
                    // InternalMeasurementDSL.g:405:4: ( (lv_tool_3_0= ruleSoftwareTool ) )
                    // InternalMeasurementDSL.g:406:5: (lv_tool_3_0= ruleSoftwareTool )
                    {
                    // InternalMeasurementDSL.g:406:5: (lv_tool_3_0= ruleSoftwareTool )
                    // InternalMeasurementDSL.g:407:6: lv_tool_3_0= ruleSoftwareTool
                    {

                    						newCompositeNode(grammarAccess.getSoftwareApproachAccess().getToolSoftwareToolParserRuleCall_3_0_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_tool_3_0=ruleSoftwareTool();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getSoftwareApproachRule());
                    						}
                    						set(
                    							current,
                    							"tool",
                    							lv_tool_3_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.SoftwareTool");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:425:4: ( (lv_otherTool_4_0= ruleOtherTool ) )
                    {
                    // InternalMeasurementDSL.g:425:4: ( (lv_otherTool_4_0= ruleOtherTool ) )
                    // InternalMeasurementDSL.g:426:5: (lv_otherTool_4_0= ruleOtherTool )
                    {
                    // InternalMeasurementDSL.g:426:5: (lv_otherTool_4_0= ruleOtherTool )
                    // InternalMeasurementDSL.g:427:6: lv_otherTool_4_0= ruleOtherTool
                    {

                    						newCompositeNode(grammarAccess.getSoftwareApproachAccess().getOtherToolOtherToolParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_otherTool_4_0=ruleOtherTool();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getSoftwareApproachRule());
                    						}
                    						set(
                    							current,
                    							"otherTool",
                    							lv_otherTool_4_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.OtherTool");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "ruleSoftwareApproach"


    // $ANTLR start "entryRuleHardwareApproach"
    // InternalMeasurementDSL.g:449:1: entryRuleHardwareApproach returns [EObject current=null] : iv_ruleHardwareApproach= ruleHardwareApproach EOF ;
    public final EObject entryRuleHardwareApproach() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHardwareApproach = null;


        try {
            // InternalMeasurementDSL.g:449:57: (iv_ruleHardwareApproach= ruleHardwareApproach EOF )
            // InternalMeasurementDSL.g:450:2: iv_ruleHardwareApproach= ruleHardwareApproach EOF
            {
             newCompositeNode(grammarAccess.getHardwareApproachRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHardwareApproach=ruleHardwareApproach();

            state._fsp--;

             current =iv_ruleHardwareApproach; 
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
    // $ANTLR end "entryRuleHardwareApproach"


    // $ANTLR start "ruleHardwareApproach"
    // InternalMeasurementDSL.g:456:1: ruleHardwareApproach returns [EObject current=null] : (otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'hardware' ( ( (lv_tool_3_0= ruleHardwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) ) ) ;
    public final EObject ruleHardwareApproach() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        EObject lv_tool_3_0 = null;

        EObject lv_otherTool_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:462:2: ( (otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'hardware' ( ( (lv_tool_3_0= ruleHardwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) ) ) )
            // InternalMeasurementDSL.g:463:2: (otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'hardware' ( ( (lv_tool_3_0= ruleHardwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) ) )
            {
            // InternalMeasurementDSL.g:463:2: (otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'hardware' ( ( (lv_tool_3_0= ruleHardwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) ) )
            // InternalMeasurementDSL.g:464:3: otherlv_0= 'approach' otherlv_1= ':' otherlv_2= 'hardware' ( ( (lv_tool_3_0= ruleHardwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) )
            {
            otherlv_0=(Token)match(input,22,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getHardwareApproachAccess().getApproachKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_14); 

            			newLeafNode(otherlv_1, grammarAccess.getHardwareApproachAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,24,FOLLOW_13); 

            			newLeafNode(otherlv_2, grammarAccess.getHardwareApproachAccess().getHardwareKeyword_2());
            		
            // InternalMeasurementDSL.g:476:3: ( ( (lv_tool_3_0= ruleHardwareTool ) ) | ( (lv_otherTool_4_0= ruleOtherTool ) ) )
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==25) ) {
                int LA5_1 = input.LA(2);

                if ( (LA5_1==12) ) {
                    int LA5_2 = input.LA(3);

                    if ( (LA5_2==33) ) {
                        alt5=1;
                    }
                    else if ( (LA5_2==RULE_ID) ) {
                        alt5=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 5, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 5, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }
            switch (alt5) {
                case 1 :
                    // InternalMeasurementDSL.g:477:4: ( (lv_tool_3_0= ruleHardwareTool ) )
                    {
                    // InternalMeasurementDSL.g:477:4: ( (lv_tool_3_0= ruleHardwareTool ) )
                    // InternalMeasurementDSL.g:478:5: (lv_tool_3_0= ruleHardwareTool )
                    {
                    // InternalMeasurementDSL.g:478:5: (lv_tool_3_0= ruleHardwareTool )
                    // InternalMeasurementDSL.g:479:6: lv_tool_3_0= ruleHardwareTool
                    {

                    						newCompositeNode(grammarAccess.getHardwareApproachAccess().getToolHardwareToolParserRuleCall_3_0_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_tool_3_0=ruleHardwareTool();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getHardwareApproachRule());
                    						}
                    						set(
                    							current,
                    							"tool",
                    							lv_tool_3_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.HardwareTool");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:497:4: ( (lv_otherTool_4_0= ruleOtherTool ) )
                    {
                    // InternalMeasurementDSL.g:497:4: ( (lv_otherTool_4_0= ruleOtherTool ) )
                    // InternalMeasurementDSL.g:498:5: (lv_otherTool_4_0= ruleOtherTool )
                    {
                    // InternalMeasurementDSL.g:498:5: (lv_otherTool_4_0= ruleOtherTool )
                    // InternalMeasurementDSL.g:499:6: lv_otherTool_4_0= ruleOtherTool
                    {

                    						newCompositeNode(grammarAccess.getHardwareApproachAccess().getOtherToolOtherToolParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_otherTool_4_0=ruleOtherTool();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getHardwareApproachRule());
                    						}
                    						set(
                    							current,
                    							"otherTool",
                    							lv_otherTool_4_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.OtherTool");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "ruleHardwareApproach"


    // $ANTLR start "entryRuleSoftwareTool"
    // InternalMeasurementDSL.g:521:1: entryRuleSoftwareTool returns [EObject current=null] : iv_ruleSoftwareTool= ruleSoftwareTool EOF ;
    public final EObject entryRuleSoftwareTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSoftwareTool = null;


        try {
            // InternalMeasurementDSL.g:521:53: (iv_ruleSoftwareTool= ruleSoftwareTool EOF )
            // InternalMeasurementDSL.g:522:2: iv_ruleSoftwareTool= ruleSoftwareTool EOF
            {
             newCompositeNode(grammarAccess.getSoftwareToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSoftwareTool=ruleSoftwareTool();

            state._fsp--;

             current =iv_ruleSoftwareTool; 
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
    // $ANTLR end "entryRuleSoftwareTool"


    // $ANTLR start "ruleSoftwareTool"
    // InternalMeasurementDSL.g:528:1: ruleSoftwareTool returns [EObject current=null] : (this_PerfTool_0= rulePerfTool | this_IntelPowerGadgetTool_1= ruleIntelPowerGadgetTool | this_RAPLTool_2= ruleRAPLTool | this_NvidiaSmiTool_3= ruleNvidiaSmiTool | this_LIKWIDTool_4= ruleLIKWIDTool | this_PCMTool_5= rulePCMTool ) ;
    public final EObject ruleSoftwareTool() throws RecognitionException {
        EObject current = null;

        EObject this_PerfTool_0 = null;

        EObject this_IntelPowerGadgetTool_1 = null;

        EObject this_RAPLTool_2 = null;

        EObject this_NvidiaSmiTool_3 = null;

        EObject this_LIKWIDTool_4 = null;

        EObject this_PCMTool_5 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:534:2: ( (this_PerfTool_0= rulePerfTool | this_IntelPowerGadgetTool_1= ruleIntelPowerGadgetTool | this_RAPLTool_2= ruleRAPLTool | this_NvidiaSmiTool_3= ruleNvidiaSmiTool | this_LIKWIDTool_4= ruleLIKWIDTool | this_PCMTool_5= rulePCMTool ) )
            // InternalMeasurementDSL.g:535:2: (this_PerfTool_0= rulePerfTool | this_IntelPowerGadgetTool_1= ruleIntelPowerGadgetTool | this_RAPLTool_2= ruleRAPLTool | this_NvidiaSmiTool_3= ruleNvidiaSmiTool | this_LIKWIDTool_4= ruleLIKWIDTool | this_PCMTool_5= rulePCMTool )
            {
            // InternalMeasurementDSL.g:535:2: (this_PerfTool_0= rulePerfTool | this_IntelPowerGadgetTool_1= ruleIntelPowerGadgetTool | this_RAPLTool_2= ruleRAPLTool | this_NvidiaSmiTool_3= ruleNvidiaSmiTool | this_LIKWIDTool_4= ruleLIKWIDTool | this_PCMTool_5= rulePCMTool )
            int alt6=6;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==25) ) {
                int LA6_1 = input.LA(2);

                if ( (LA6_1==12) ) {
                    switch ( input.LA(3) ) {
                    case 26:
                        {
                        alt6=1;
                        }
                        break;
                    case 28:
                        {
                        alt6=2;
                        }
                        break;
                    case 29:
                        {
                        alt6=3;
                        }
                        break;
                    case 30:
                        {
                        alt6=4;
                        }
                        break;
                    case 31:
                        {
                        alt6=5;
                        }
                        break;
                    case 32:
                        {
                        alt6=6;
                        }
                        break;
                    default:
                        NoViableAltException nvae =
                            new NoViableAltException("", 6, 2, input);

                        throw nvae;
                    }

                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 6, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalMeasurementDSL.g:536:3: this_PerfTool_0= rulePerfTool
                    {

                    			newCompositeNode(grammarAccess.getSoftwareToolAccess().getPerfToolParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_PerfTool_0=rulePerfTool();

                    state._fsp--;


                    			current = this_PerfTool_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:545:3: this_IntelPowerGadgetTool_1= ruleIntelPowerGadgetTool
                    {

                    			newCompositeNode(grammarAccess.getSoftwareToolAccess().getIntelPowerGadgetToolParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_IntelPowerGadgetTool_1=ruleIntelPowerGadgetTool();

                    state._fsp--;


                    			current = this_IntelPowerGadgetTool_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalMeasurementDSL.g:554:3: this_RAPLTool_2= ruleRAPLTool
                    {

                    			newCompositeNode(grammarAccess.getSoftwareToolAccess().getRAPLToolParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_RAPLTool_2=ruleRAPLTool();

                    state._fsp--;


                    			current = this_RAPLTool_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalMeasurementDSL.g:563:3: this_NvidiaSmiTool_3= ruleNvidiaSmiTool
                    {

                    			newCompositeNode(grammarAccess.getSoftwareToolAccess().getNvidiaSmiToolParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_NvidiaSmiTool_3=ruleNvidiaSmiTool();

                    state._fsp--;


                    			current = this_NvidiaSmiTool_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalMeasurementDSL.g:572:3: this_LIKWIDTool_4= ruleLIKWIDTool
                    {

                    			newCompositeNode(grammarAccess.getSoftwareToolAccess().getLIKWIDToolParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_LIKWIDTool_4=ruleLIKWIDTool();

                    state._fsp--;


                    			current = this_LIKWIDTool_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalMeasurementDSL.g:581:3: this_PCMTool_5= rulePCMTool
                    {

                    			newCompositeNode(grammarAccess.getSoftwareToolAccess().getPCMToolParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_PCMTool_5=rulePCMTool();

                    state._fsp--;


                    			current = this_PCMTool_5;
                    			afterParserOrEnumRuleCall();
                    		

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
    // $ANTLR end "ruleSoftwareTool"


    // $ANTLR start "entryRulePerfTool"
    // InternalMeasurementDSL.g:593:1: entryRulePerfTool returns [EObject current=null] : iv_rulePerfTool= rulePerfTool EOF ;
    public final EObject entryRulePerfTool() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePerfTool = null;


        try {
            // InternalMeasurementDSL.g:593:49: (iv_rulePerfTool= rulePerfTool EOF )
            // InternalMeasurementDSL.g:594:2: iv_rulePerfTool= rulePerfTool EOF
            {
             newCompositeNode(grammarAccess.getPerfToolRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePerfTool=rulePerfTool();

            state._fsp--;

             current =iv_rulePerfTool; 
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
    // $ANTLR end "entryRulePerfTool"


    // $ANTLR start "rulePerfTool"
    // InternalMeasurementDSL.g:600:1: rulePerfTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'perf' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePerfConfig ) ) )? ) ;
    public final EObject rulePerfTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_config_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:606:2: ( (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'perf' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePerfConfig ) ) )? ) )
            // InternalMeasurementDSL.g:607:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'perf' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePerfConfig ) ) )? )
            {
            // InternalMeasurementDSL.g:607:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'perf' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePerfConfig ) ) )? )
            // InternalMeasurementDSL.g:608:3: otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'perf' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePerfConfig ) ) )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getPerfToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_15); 

            			newLeafNode(otherlv_1, grammarAccess.getPerfToolAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,26,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getPerfToolAccess().getPerfKeyword_2());
            		
            // InternalMeasurementDSL.g:620:3: (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePerfConfig ) ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==27) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalMeasurementDSL.g:621:4: otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePerfConfig ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getPerfToolAccess().getConfigKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_17); 

                    				newLeafNode(otherlv_4, grammarAccess.getPerfToolAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:629:4: ( (lv_config_5_0= rulePerfConfig ) )
                    // InternalMeasurementDSL.g:630:5: (lv_config_5_0= rulePerfConfig )
                    {
                    // InternalMeasurementDSL.g:630:5: (lv_config_5_0= rulePerfConfig )
                    // InternalMeasurementDSL.g:631:6: lv_config_5_0= rulePerfConfig
                    {

                    						newCompositeNode(grammarAccess.getPerfToolAccess().getConfigPerfConfigParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_config_5_0=rulePerfConfig();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getPerfToolRule());
                    						}
                    						set(
                    							current,
                    							"config",
                    							lv_config_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.PerfConfig");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "rulePerfTool"


    // $ANTLR start "entryRuleIntelPowerGadgetTool"
    // InternalMeasurementDSL.g:653:1: entryRuleIntelPowerGadgetTool returns [EObject current=null] : iv_ruleIntelPowerGadgetTool= ruleIntelPowerGadgetTool EOF ;
    public final EObject entryRuleIntelPowerGadgetTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIntelPowerGadgetTool = null;


        try {
            // InternalMeasurementDSL.g:653:61: (iv_ruleIntelPowerGadgetTool= ruleIntelPowerGadgetTool EOF )
            // InternalMeasurementDSL.g:654:2: iv_ruleIntelPowerGadgetTool= ruleIntelPowerGadgetTool EOF
            {
             newCompositeNode(grammarAccess.getIntelPowerGadgetToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIntelPowerGadgetTool=ruleIntelPowerGadgetTool();

            state._fsp--;

             current =iv_ruleIntelPowerGadgetTool; 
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
    // $ANTLR end "entryRuleIntelPowerGadgetTool"


    // $ANTLR start "ruleIntelPowerGadgetTool"
    // InternalMeasurementDSL.g:660:1: ruleIntelPowerGadgetTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'IntelPowerGadget' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleIPGConfig ) ) )? ) ;
    public final EObject ruleIntelPowerGadgetTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_config_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:666:2: ( (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'IntelPowerGadget' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleIPGConfig ) ) )? ) )
            // InternalMeasurementDSL.g:667:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'IntelPowerGadget' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleIPGConfig ) ) )? )
            {
            // InternalMeasurementDSL.g:667:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'IntelPowerGadget' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleIPGConfig ) ) )? )
            // InternalMeasurementDSL.g:668:3: otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'IntelPowerGadget' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleIPGConfig ) ) )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getIntelPowerGadgetToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_18); 

            			newLeafNode(otherlv_1, grammarAccess.getIntelPowerGadgetToolAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,28,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getIntelPowerGadgetToolAccess().getIntelPowerGadgetKeyword_2());
            		
            // InternalMeasurementDSL.g:680:3: (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleIPGConfig ) ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==27) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalMeasurementDSL.g:681:4: otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleIPGConfig ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getIntelPowerGadgetToolAccess().getConfigKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_17); 

                    				newLeafNode(otherlv_4, grammarAccess.getIntelPowerGadgetToolAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:689:4: ( (lv_config_5_0= ruleIPGConfig ) )
                    // InternalMeasurementDSL.g:690:5: (lv_config_5_0= ruleIPGConfig )
                    {
                    // InternalMeasurementDSL.g:690:5: (lv_config_5_0= ruleIPGConfig )
                    // InternalMeasurementDSL.g:691:6: lv_config_5_0= ruleIPGConfig
                    {

                    						newCompositeNode(grammarAccess.getIntelPowerGadgetToolAccess().getConfigIPGConfigParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_config_5_0=ruleIPGConfig();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getIntelPowerGadgetToolRule());
                    						}
                    						set(
                    							current,
                    							"config",
                    							lv_config_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.IPGConfig");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "ruleIntelPowerGadgetTool"


    // $ANTLR start "entryRuleRAPLTool"
    // InternalMeasurementDSL.g:713:1: entryRuleRAPLTool returns [EObject current=null] : iv_ruleRAPLTool= ruleRAPLTool EOF ;
    public final EObject entryRuleRAPLTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRAPLTool = null;


        try {
            // InternalMeasurementDSL.g:713:49: (iv_ruleRAPLTool= ruleRAPLTool EOF )
            // InternalMeasurementDSL.g:714:2: iv_ruleRAPLTool= ruleRAPLTool EOF
            {
             newCompositeNode(grammarAccess.getRAPLToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRAPLTool=ruleRAPLTool();

            state._fsp--;

             current =iv_ruleRAPLTool; 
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
    // $ANTLR end "entryRuleRAPLTool"


    // $ANTLR start "ruleRAPLTool"
    // InternalMeasurementDSL.g:720:1: ruleRAPLTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'RAPL' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleRAPLConfig ) ) )? ) ;
    public final EObject ruleRAPLTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_config_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:726:2: ( (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'RAPL' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleRAPLConfig ) ) )? ) )
            // InternalMeasurementDSL.g:727:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'RAPL' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleRAPLConfig ) ) )? )
            {
            // InternalMeasurementDSL.g:727:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'RAPL' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleRAPLConfig ) ) )? )
            // InternalMeasurementDSL.g:728:3: otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'RAPL' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleRAPLConfig ) ) )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getRAPLToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_19); 

            			newLeafNode(otherlv_1, grammarAccess.getRAPLToolAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,29,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getRAPLToolAccess().getRAPLKeyword_2());
            		
            // InternalMeasurementDSL.g:740:3: (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleRAPLConfig ) ) )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==27) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalMeasurementDSL.g:741:4: otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleRAPLConfig ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getRAPLToolAccess().getConfigKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_20); 

                    				newLeafNode(otherlv_4, grammarAccess.getRAPLToolAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:749:4: ( (lv_config_5_0= ruleRAPLConfig ) )
                    // InternalMeasurementDSL.g:750:5: (lv_config_5_0= ruleRAPLConfig )
                    {
                    // InternalMeasurementDSL.g:750:5: (lv_config_5_0= ruleRAPLConfig )
                    // InternalMeasurementDSL.g:751:6: lv_config_5_0= ruleRAPLConfig
                    {

                    						newCompositeNode(grammarAccess.getRAPLToolAccess().getConfigRAPLConfigParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_config_5_0=ruleRAPLConfig();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getRAPLToolRule());
                    						}
                    						set(
                    							current,
                    							"config",
                    							lv_config_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.RAPLConfig");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "ruleRAPLTool"


    // $ANTLR start "entryRuleNvidiaSmiTool"
    // InternalMeasurementDSL.g:773:1: entryRuleNvidiaSmiTool returns [EObject current=null] : iv_ruleNvidiaSmiTool= ruleNvidiaSmiTool EOF ;
    public final EObject entryRuleNvidiaSmiTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNvidiaSmiTool = null;


        try {
            // InternalMeasurementDSL.g:773:54: (iv_ruleNvidiaSmiTool= ruleNvidiaSmiTool EOF )
            // InternalMeasurementDSL.g:774:2: iv_ruleNvidiaSmiTool= ruleNvidiaSmiTool EOF
            {
             newCompositeNode(grammarAccess.getNvidiaSmiToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNvidiaSmiTool=ruleNvidiaSmiTool();

            state._fsp--;

             current =iv_ruleNvidiaSmiTool; 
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
    // $ANTLR end "entryRuleNvidiaSmiTool"


    // $ANTLR start "ruleNvidiaSmiTool"
    // InternalMeasurementDSL.g:780:1: ruleNvidiaSmiTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'nvidiaSmi' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleNvidiaConfig ) ) )? ) ;
    public final EObject ruleNvidiaSmiTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_config_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:786:2: ( (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'nvidiaSmi' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleNvidiaConfig ) ) )? ) )
            // InternalMeasurementDSL.g:787:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'nvidiaSmi' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleNvidiaConfig ) ) )? )
            {
            // InternalMeasurementDSL.g:787:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'nvidiaSmi' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleNvidiaConfig ) ) )? )
            // InternalMeasurementDSL.g:788:3: otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'nvidiaSmi' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleNvidiaConfig ) ) )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getNvidiaSmiToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_21); 

            			newLeafNode(otherlv_1, grammarAccess.getNvidiaSmiToolAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,30,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getNvidiaSmiToolAccess().getNvidiaSmiKeyword_2());
            		
            // InternalMeasurementDSL.g:800:3: (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleNvidiaConfig ) ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==27) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalMeasurementDSL.g:801:4: otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleNvidiaConfig ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getNvidiaSmiToolAccess().getConfigKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_22); 

                    				newLeafNode(otherlv_4, grammarAccess.getNvidiaSmiToolAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:809:4: ( (lv_config_5_0= ruleNvidiaConfig ) )
                    // InternalMeasurementDSL.g:810:5: (lv_config_5_0= ruleNvidiaConfig )
                    {
                    // InternalMeasurementDSL.g:810:5: (lv_config_5_0= ruleNvidiaConfig )
                    // InternalMeasurementDSL.g:811:6: lv_config_5_0= ruleNvidiaConfig
                    {

                    						newCompositeNode(grammarAccess.getNvidiaSmiToolAccess().getConfigNvidiaConfigParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_config_5_0=ruleNvidiaConfig();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getNvidiaSmiToolRule());
                    						}
                    						set(
                    							current,
                    							"config",
                    							lv_config_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.NvidiaConfig");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "ruleNvidiaSmiTool"


    // $ANTLR start "entryRuleLIKWIDTool"
    // InternalMeasurementDSL.g:833:1: entryRuleLIKWIDTool returns [EObject current=null] : iv_ruleLIKWIDTool= ruleLIKWIDTool EOF ;
    public final EObject entryRuleLIKWIDTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLIKWIDTool = null;


        try {
            // InternalMeasurementDSL.g:833:51: (iv_ruleLIKWIDTool= ruleLIKWIDTool EOF )
            // InternalMeasurementDSL.g:834:2: iv_ruleLIKWIDTool= ruleLIKWIDTool EOF
            {
             newCompositeNode(grammarAccess.getLIKWIDToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLIKWIDTool=ruleLIKWIDTool();

            state._fsp--;

             current =iv_ruleLIKWIDTool; 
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
    // $ANTLR end "entryRuleLIKWIDTool"


    // $ANTLR start "ruleLIKWIDTool"
    // InternalMeasurementDSL.g:840:1: ruleLIKWIDTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'LIKWID' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleLIKWIDConfig ) ) )? ) ;
    public final EObject ruleLIKWIDTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_config_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:846:2: ( (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'LIKWID' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleLIKWIDConfig ) ) )? ) )
            // InternalMeasurementDSL.g:847:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'LIKWID' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleLIKWIDConfig ) ) )? )
            {
            // InternalMeasurementDSL.g:847:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'LIKWID' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleLIKWIDConfig ) ) )? )
            // InternalMeasurementDSL.g:848:3: otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'LIKWID' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleLIKWIDConfig ) ) )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getLIKWIDToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_23); 

            			newLeafNode(otherlv_1, grammarAccess.getLIKWIDToolAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,31,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getLIKWIDToolAccess().getLIKWIDKeyword_2());
            		
            // InternalMeasurementDSL.g:860:3: (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleLIKWIDConfig ) ) )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==27) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalMeasurementDSL.g:861:4: otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleLIKWIDConfig ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getLIKWIDToolAccess().getConfigKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_17); 

                    				newLeafNode(otherlv_4, grammarAccess.getLIKWIDToolAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:869:4: ( (lv_config_5_0= ruleLIKWIDConfig ) )
                    // InternalMeasurementDSL.g:870:5: (lv_config_5_0= ruleLIKWIDConfig )
                    {
                    // InternalMeasurementDSL.g:870:5: (lv_config_5_0= ruleLIKWIDConfig )
                    // InternalMeasurementDSL.g:871:6: lv_config_5_0= ruleLIKWIDConfig
                    {

                    						newCompositeNode(grammarAccess.getLIKWIDToolAccess().getConfigLIKWIDConfigParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_config_5_0=ruleLIKWIDConfig();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getLIKWIDToolRule());
                    						}
                    						set(
                    							current,
                    							"config",
                    							lv_config_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.LIKWIDConfig");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "ruleLIKWIDTool"


    // $ANTLR start "entryRulePCMTool"
    // InternalMeasurementDSL.g:893:1: entryRulePCMTool returns [EObject current=null] : iv_rulePCMTool= rulePCMTool EOF ;
    public final EObject entryRulePCMTool() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePCMTool = null;


        try {
            // InternalMeasurementDSL.g:893:48: (iv_rulePCMTool= rulePCMTool EOF )
            // InternalMeasurementDSL.g:894:2: iv_rulePCMTool= rulePCMTool EOF
            {
             newCompositeNode(grammarAccess.getPCMToolRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePCMTool=rulePCMTool();

            state._fsp--;

             current =iv_rulePCMTool; 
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
    // $ANTLR end "entryRulePCMTool"


    // $ANTLR start "rulePCMTool"
    // InternalMeasurementDSL.g:900:1: rulePCMTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'PCM' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePCMConfig ) ) )? ) ;
    public final EObject rulePCMTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_config_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:906:2: ( (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'PCM' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePCMConfig ) ) )? ) )
            // InternalMeasurementDSL.g:907:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'PCM' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePCMConfig ) ) )? )
            {
            // InternalMeasurementDSL.g:907:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'PCM' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePCMConfig ) ) )? )
            // InternalMeasurementDSL.g:908:3: otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'PCM' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePCMConfig ) ) )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getPCMToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_24); 

            			newLeafNode(otherlv_1, grammarAccess.getPCMToolAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,32,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getPCMToolAccess().getPCMKeyword_2());
            		
            // InternalMeasurementDSL.g:920:3: (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePCMConfig ) ) )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==27) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalMeasurementDSL.g:921:4: otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= rulePCMConfig ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getPCMToolAccess().getConfigKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_25); 

                    				newLeafNode(otherlv_4, grammarAccess.getPCMToolAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:929:4: ( (lv_config_5_0= rulePCMConfig ) )
                    // InternalMeasurementDSL.g:930:5: (lv_config_5_0= rulePCMConfig )
                    {
                    // InternalMeasurementDSL.g:930:5: (lv_config_5_0= rulePCMConfig )
                    // InternalMeasurementDSL.g:931:6: lv_config_5_0= rulePCMConfig
                    {

                    						newCompositeNode(grammarAccess.getPCMToolAccess().getConfigPCMConfigParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_config_5_0=rulePCMConfig();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getPCMToolRule());
                    						}
                    						set(
                    							current,
                    							"config",
                    							lv_config_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.PCMConfig");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "rulePCMTool"


    // $ANTLR start "entryRuleHardwareTool"
    // InternalMeasurementDSL.g:953:1: entryRuleHardwareTool returns [EObject current=null] : iv_ruleHardwareTool= ruleHardwareTool EOF ;
    public final EObject entryRuleHardwareTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHardwareTool = null;


        try {
            // InternalMeasurementDSL.g:953:53: (iv_ruleHardwareTool= ruleHardwareTool EOF )
            // InternalMeasurementDSL.g:954:2: iv_ruleHardwareTool= ruleHardwareTool EOF
            {
             newCompositeNode(grammarAccess.getHardwareToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHardwareTool=ruleHardwareTool();

            state._fsp--;

             current =iv_ruleHardwareTool; 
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
    // $ANTLR end "entryRuleHardwareTool"


    // $ANTLR start "ruleHardwareTool"
    // InternalMeasurementDSL.g:960:1: ruleHardwareTool returns [EObject current=null] : this_EETTool_0= ruleEETTool ;
    public final EObject ruleHardwareTool() throws RecognitionException {
        EObject current = null;

        EObject this_EETTool_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:966:2: (this_EETTool_0= ruleEETTool )
            // InternalMeasurementDSL.g:967:2: this_EETTool_0= ruleEETTool
            {

            		newCompositeNode(grammarAccess.getHardwareToolAccess().getEETToolParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_EETTool_0=ruleEETTool();

            state._fsp--;


            		current = this_EETTool_0;
            		afterParserOrEnumRuleCall();
            	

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
    // $ANTLR end "ruleHardwareTool"


    // $ANTLR start "entryRuleEETTool"
    // InternalMeasurementDSL.g:978:1: entryRuleEETTool returns [EObject current=null] : iv_ruleEETTool= ruleEETTool EOF ;
    public final EObject entryRuleEETTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEETTool = null;


        try {
            // InternalMeasurementDSL.g:978:48: (iv_ruleEETTool= ruleEETTool EOF )
            // InternalMeasurementDSL.g:979:2: iv_ruleEETTool= ruleEETTool EOF
            {
             newCompositeNode(grammarAccess.getEETToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEETTool=ruleEETTool();

            state._fsp--;

             current =iv_ruleEETTool; 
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
    // $ANTLR end "entryRuleEETTool"


    // $ANTLR start "ruleEETTool"
    // InternalMeasurementDSL.g:985:1: ruleEETTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'EET' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleEETConfig ) ) )? ) ;
    public final EObject ruleEETTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_config_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:991:2: ( (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'EET' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleEETConfig ) ) )? ) )
            // InternalMeasurementDSL.g:992:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'EET' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleEETConfig ) ) )? )
            {
            // InternalMeasurementDSL.g:992:2: (otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'EET' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleEETConfig ) ) )? )
            // InternalMeasurementDSL.g:993:3: otherlv_0= 'tool' otherlv_1= ':' otherlv_2= 'EET' (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleEETConfig ) ) )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getEETToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_26); 

            			newLeafNode(otherlv_1, grammarAccess.getEETToolAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,33,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getEETToolAccess().getEETKeyword_2());
            		
            // InternalMeasurementDSL.g:1005:3: (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleEETConfig ) ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==27) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalMeasurementDSL.g:1006:4: otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleEETConfig ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getEETToolAccess().getConfigKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_27); 

                    				newLeafNode(otherlv_4, grammarAccess.getEETToolAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:1014:4: ( (lv_config_5_0= ruleEETConfig ) )
                    // InternalMeasurementDSL.g:1015:5: (lv_config_5_0= ruleEETConfig )
                    {
                    // InternalMeasurementDSL.g:1015:5: (lv_config_5_0= ruleEETConfig )
                    // InternalMeasurementDSL.g:1016:6: lv_config_5_0= ruleEETConfig
                    {

                    						newCompositeNode(grammarAccess.getEETToolAccess().getConfigEETConfigParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_config_5_0=ruleEETConfig();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEETToolRule());
                    						}
                    						set(
                    							current,
                    							"config",
                    							lv_config_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.EETConfig");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "ruleEETTool"


    // $ANTLR start "entryRuleOtherTool"
    // InternalMeasurementDSL.g:1038:1: entryRuleOtherTool returns [EObject current=null] : iv_ruleOtherTool= ruleOtherTool EOF ;
    public final EObject entryRuleOtherTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOtherTool = null;


        try {
            // InternalMeasurementDSL.g:1038:50: (iv_ruleOtherTool= ruleOtherTool EOF )
            // InternalMeasurementDSL.g:1039:2: iv_ruleOtherTool= ruleOtherTool EOF
            {
             newCompositeNode(grammarAccess.getOtherToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleOtherTool=ruleOtherTool();

            state._fsp--;

             current =iv_ruleOtherTool; 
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
    // $ANTLR end "entryRuleOtherTool"


    // $ANTLR start "ruleOtherTool"
    // InternalMeasurementDSL.g:1045:1: ruleOtherTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleConfigBlock ) ) )? ) ;
    public final EObject ruleOtherTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_config_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1051:2: ( (otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleConfigBlock ) ) )? ) )
            // InternalMeasurementDSL.g:1052:2: (otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleConfigBlock ) ) )? )
            {
            // InternalMeasurementDSL.g:1052:2: (otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleConfigBlock ) ) )? )
            // InternalMeasurementDSL.g:1053:3: otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_ID ) ) (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleConfigBlock ) ) )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getOtherToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_28); 

            			newLeafNode(otherlv_1, grammarAccess.getOtherToolAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:1061:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalMeasurementDSL.g:1062:4: (lv_name_2_0= RULE_ID )
            {
            // InternalMeasurementDSL.g:1062:4: (lv_name_2_0= RULE_ID )
            // InternalMeasurementDSL.g:1063:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_16); 

            					newLeafNode(lv_name_2_0, grammarAccess.getOtherToolAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getOtherToolRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalMeasurementDSL.g:1079:3: (otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleConfigBlock ) ) )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==27) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalMeasurementDSL.g:1080:4: otherlv_3= 'config' otherlv_4= ':' ( (lv_config_5_0= ruleConfigBlock ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getOtherToolAccess().getConfigKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_28); 

                    				newLeafNode(otherlv_4, grammarAccess.getOtherToolAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:1088:4: ( (lv_config_5_0= ruleConfigBlock ) )
                    // InternalMeasurementDSL.g:1089:5: (lv_config_5_0= ruleConfigBlock )
                    {
                    // InternalMeasurementDSL.g:1089:5: (lv_config_5_0= ruleConfigBlock )
                    // InternalMeasurementDSL.g:1090:6: lv_config_5_0= ruleConfigBlock
                    {

                    						newCompositeNode(grammarAccess.getOtherToolAccess().getConfigConfigBlockParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_config_5_0=ruleConfigBlock();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getOtherToolRule());
                    						}
                    						set(
                    							current,
                    							"config",
                    							lv_config_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.ConfigBlock");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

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
    // $ANTLR end "ruleOtherTool"


    // $ANTLR start "entryRuleConfigBlock"
    // InternalMeasurementDSL.g:1112:1: entryRuleConfigBlock returns [EObject current=null] : iv_ruleConfigBlock= ruleConfigBlock EOF ;
    public final EObject entryRuleConfigBlock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConfigBlock = null;


        try {
            // InternalMeasurementDSL.g:1112:52: (iv_ruleConfigBlock= ruleConfigBlock EOF )
            // InternalMeasurementDSL.g:1113:2: iv_ruleConfigBlock= ruleConfigBlock EOF
            {
             newCompositeNode(grammarAccess.getConfigBlockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConfigBlock=ruleConfigBlock();

            state._fsp--;

             current =iv_ruleConfigBlock; 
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
    // $ANTLR end "entryRuleConfigBlock"


    // $ANTLR start "ruleConfigBlock"
    // InternalMeasurementDSL.g:1119:1: ruleConfigBlock returns [EObject current=null] : ( (lv_entries_0_0= ruleConfigEntry ) )+ ;
    public final EObject ruleConfigBlock() throws RecognitionException {
        EObject current = null;

        EObject lv_entries_0_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1125:2: ( ( (lv_entries_0_0= ruleConfigEntry ) )+ )
            // InternalMeasurementDSL.g:1126:2: ( (lv_entries_0_0= ruleConfigEntry ) )+
            {
            // InternalMeasurementDSL.g:1126:2: ( (lv_entries_0_0= ruleConfigEntry ) )+
            int cnt15=0;
            loop15:
            do {
                int alt15=2;
                int LA15_0 = input.LA(1);

                if ( (LA15_0==RULE_ID) ) {
                    alt15=1;
                }


                switch (alt15) {
            	case 1 :
            	    // InternalMeasurementDSL.g:1127:3: (lv_entries_0_0= ruleConfigEntry )
            	    {
            	    // InternalMeasurementDSL.g:1127:3: (lv_entries_0_0= ruleConfigEntry )
            	    // InternalMeasurementDSL.g:1128:4: lv_entries_0_0= ruleConfigEntry
            	    {

            	    				newCompositeNode(grammarAccess.getConfigBlockAccess().getEntriesConfigEntryParserRuleCall_0());
            	    			
            	    pushFollow(FOLLOW_29);
            	    lv_entries_0_0=ruleConfigEntry();

            	    state._fsp--;


            	    				if (current==null) {
            	    					current = createModelElementForParent(grammarAccess.getConfigBlockRule());
            	    				}
            	    				add(
            	    					current,
            	    					"entries",
            	    					lv_entries_0_0,
            	    					"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.ConfigEntry");
            	    				afterParserOrEnumRuleCall();
            	    			

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt15 >= 1 ) break loop15;
                        EarlyExitException eee =
                            new EarlyExitException(15, input);
                        throw eee;
                }
                cnt15++;
            } while (true);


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
    // $ANTLR end "ruleConfigBlock"


    // $ANTLR start "entryRuleConfigEntry"
    // InternalMeasurementDSL.g:1148:1: entryRuleConfigEntry returns [EObject current=null] : iv_ruleConfigEntry= ruleConfigEntry EOF ;
    public final EObject entryRuleConfigEntry() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConfigEntry = null;


        try {
            // InternalMeasurementDSL.g:1148:52: (iv_ruleConfigEntry= ruleConfigEntry EOF )
            // InternalMeasurementDSL.g:1149:2: iv_ruleConfigEntry= ruleConfigEntry EOF
            {
             newCompositeNode(grammarAccess.getConfigEntryRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConfigEntry=ruleConfigEntry();

            state._fsp--;

             current =iv_ruleConfigEntry; 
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
    // $ANTLR end "entryRuleConfigEntry"


    // $ANTLR start "ruleConfigEntry"
    // InternalMeasurementDSL.g:1155:1: ruleConfigEntry returns [EObject current=null] : ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_values_2_0= ruleConfigValue ) ) (otherlv_3= ',' ( (lv_values_4_0= ruleConfigValue ) ) )* ) ;
    public final EObject ruleConfigEntry() throws RecognitionException {
        EObject current = null;

        Token lv_key_0_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        AntlrDatatypeRuleToken lv_values_2_0 = null;

        AntlrDatatypeRuleToken lv_values_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1161:2: ( ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_values_2_0= ruleConfigValue ) ) (otherlv_3= ',' ( (lv_values_4_0= ruleConfigValue ) ) )* ) )
            // InternalMeasurementDSL.g:1162:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_values_2_0= ruleConfigValue ) ) (otherlv_3= ',' ( (lv_values_4_0= ruleConfigValue ) ) )* )
            {
            // InternalMeasurementDSL.g:1162:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_values_2_0= ruleConfigValue ) ) (otherlv_3= ',' ( (lv_values_4_0= ruleConfigValue ) ) )* )
            // InternalMeasurementDSL.g:1163:3: ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_values_2_0= ruleConfigValue ) ) (otherlv_3= ',' ( (lv_values_4_0= ruleConfigValue ) ) )*
            {
            // InternalMeasurementDSL.g:1163:3: ( (lv_key_0_0= RULE_ID ) )
            // InternalMeasurementDSL.g:1164:4: (lv_key_0_0= RULE_ID )
            {
            // InternalMeasurementDSL.g:1164:4: (lv_key_0_0= RULE_ID )
            // InternalMeasurementDSL.g:1165:5: lv_key_0_0= RULE_ID
            {
            lv_key_0_0=(Token)match(input,RULE_ID,FOLLOW_3); 

            					newLeafNode(lv_key_0_0, grammarAccess.getConfigEntryAccess().getKeyIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConfigEntryRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_1=(Token)match(input,12,FOLLOW_30); 

            			newLeafNode(otherlv_1, grammarAccess.getConfigEntryAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:1185:3: ( (lv_values_2_0= ruleConfigValue ) )
            // InternalMeasurementDSL.g:1186:4: (lv_values_2_0= ruleConfigValue )
            {
            // InternalMeasurementDSL.g:1186:4: (lv_values_2_0= ruleConfigValue )
            // InternalMeasurementDSL.g:1187:5: lv_values_2_0= ruleConfigValue
            {

            					newCompositeNode(grammarAccess.getConfigEntryAccess().getValuesConfigValueParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_31);
            lv_values_2_0=ruleConfigValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConfigEntryRule());
            					}
            					add(
            						current,
            						"values",
            						lv_values_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.ConfigValue");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:1204:3: (otherlv_3= ',' ( (lv_values_4_0= ruleConfigValue ) ) )*
            loop16:
            do {
                int alt16=2;
                int LA16_0 = input.LA(1);

                if ( (LA16_0==34) ) {
                    alt16=1;
                }


                switch (alt16) {
            	case 1 :
            	    // InternalMeasurementDSL.g:1205:4: otherlv_3= ',' ( (lv_values_4_0= ruleConfigValue ) )
            	    {
            	    otherlv_3=(Token)match(input,34,FOLLOW_30); 

            	    				newLeafNode(otherlv_3, grammarAccess.getConfigEntryAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMeasurementDSL.g:1209:4: ( (lv_values_4_0= ruleConfigValue ) )
            	    // InternalMeasurementDSL.g:1210:5: (lv_values_4_0= ruleConfigValue )
            	    {
            	    // InternalMeasurementDSL.g:1210:5: (lv_values_4_0= ruleConfigValue )
            	    // InternalMeasurementDSL.g:1211:6: lv_values_4_0= ruleConfigValue
            	    {

            	    						newCompositeNode(grammarAccess.getConfigEntryAccess().getValuesConfigValueParserRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_31);
            	    lv_values_4_0=ruleConfigValue();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getConfigEntryRule());
            	    						}
            	    						add(
            	    							current,
            	    							"values",
            	    							lv_values_4_0,
            	    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.ConfigValue");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop16;
                }
            } while (true);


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
    // $ANTLR end "ruleConfigEntry"


    // $ANTLR start "entryRuleConfigValue"
    // InternalMeasurementDSL.g:1233:1: entryRuleConfigValue returns [String current=null] : iv_ruleConfigValue= ruleConfigValue EOF ;
    public final String entryRuleConfigValue() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleConfigValue = null;


        try {
            // InternalMeasurementDSL.g:1233:51: (iv_ruleConfigValue= ruleConfigValue EOF )
            // InternalMeasurementDSL.g:1234:2: iv_ruleConfigValue= ruleConfigValue EOF
            {
             newCompositeNode(grammarAccess.getConfigValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConfigValue=ruleConfigValue();

            state._fsp--;

             current =iv_ruleConfigValue.getText(); 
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
    // $ANTLR end "entryRuleConfigValue"


    // $ANTLR start "ruleConfigValue"
    // InternalMeasurementDSL.g:1240:1: ruleConfigValue returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID | this_INT_2= RULE_INT | this_BOOLEAN_3= ruleBOOLEAN ) ;
    public final AntlrDatatypeRuleToken ruleConfigValue() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;
        Token this_INT_2=null;
        AntlrDatatypeRuleToken this_BOOLEAN_3 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1246:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID | this_INT_2= RULE_INT | this_BOOLEAN_3= ruleBOOLEAN ) )
            // InternalMeasurementDSL.g:1247:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID | this_INT_2= RULE_INT | this_BOOLEAN_3= ruleBOOLEAN )
            {
            // InternalMeasurementDSL.g:1247:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID | this_INT_2= RULE_INT | this_BOOLEAN_3= ruleBOOLEAN )
            int alt17=4;
            switch ( input.LA(1) ) {
            case RULE_STRING:
                {
                alt17=1;
                }
                break;
            case RULE_ID:
                {
                alt17=2;
                }
                break;
            case RULE_INT:
                {
                alt17=3;
                }
                break;
            case 59:
            case 60:
                {
                alt17=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 17, 0, input);

                throw nvae;
            }

            switch (alt17) {
                case 1 :
                    // InternalMeasurementDSL.g:1248:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_0);
                    		

                    			newLeafNode(this_STRING_0, grammarAccess.getConfigValueAccess().getSTRINGTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:1256:3: this_ID_1= RULE_ID
                    {
                    this_ID_1=(Token)match(input,RULE_ID,FOLLOW_2); 

                    			current.merge(this_ID_1);
                    		

                    			newLeafNode(this_ID_1, grammarAccess.getConfigValueAccess().getIDTerminalRuleCall_1());
                    		

                    }
                    break;
                case 3 :
                    // InternalMeasurementDSL.g:1264:3: this_INT_2= RULE_INT
                    {
                    this_INT_2=(Token)match(input,RULE_INT,FOLLOW_2); 

                    			current.merge(this_INT_2);
                    		

                    			newLeafNode(this_INT_2, grammarAccess.getConfigValueAccess().getINTTerminalRuleCall_2());
                    		

                    }
                    break;
                case 4 :
                    // InternalMeasurementDSL.g:1272:3: this_BOOLEAN_3= ruleBOOLEAN
                    {

                    			newCompositeNode(grammarAccess.getConfigValueAccess().getBOOLEANParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_BOOLEAN_3=ruleBOOLEAN();

                    state._fsp--;


                    			current.merge(this_BOOLEAN_3);
                    		

                    			afterParserOrEnumRuleCall();
                    		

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
    // $ANTLR end "ruleConfigValue"


    // $ANTLR start "entryRulePerfConfig"
    // InternalMeasurementDSL.g:1286:1: entryRulePerfConfig returns [EObject current=null] : iv_rulePerfConfig= rulePerfConfig EOF ;
    public final EObject entryRulePerfConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePerfConfig = null;


        try {
            // InternalMeasurementDSL.g:1286:51: (iv_rulePerfConfig= rulePerfConfig EOF )
            // InternalMeasurementDSL.g:1287:2: iv_rulePerfConfig= rulePerfConfig EOF
            {
             newCompositeNode(grammarAccess.getPerfConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePerfConfig=rulePerfConfig();

            state._fsp--;

             current =iv_rulePerfConfig; 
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
    // $ANTLR end "entryRulePerfConfig"


    // $ANTLR start "rulePerfConfig"
    // InternalMeasurementDSL.g:1293:1: rulePerfConfig returns [EObject current=null] : (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= rulePerfEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= rulePerfEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) ;
    public final EObject rulePerfConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token lv_interval_7_0=null;
        Enumerator lv_events_2_0 = null;

        Enumerator lv_events_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1299:2: ( (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= rulePerfEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= rulePerfEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) )
            // InternalMeasurementDSL.g:1300:2: (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= rulePerfEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= rulePerfEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            {
            // InternalMeasurementDSL.g:1300:2: (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= rulePerfEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= rulePerfEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            // InternalMeasurementDSL.g:1301:3: otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= rulePerfEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= rulePerfEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,35,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getPerfConfigAccess().getEventsKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_32); 

            			newLeafNode(otherlv_1, grammarAccess.getPerfConfigAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:1309:3: ( (lv_events_2_0= rulePerfEvent ) )
            // InternalMeasurementDSL.g:1310:4: (lv_events_2_0= rulePerfEvent )
            {
            // InternalMeasurementDSL.g:1310:4: (lv_events_2_0= rulePerfEvent )
            // InternalMeasurementDSL.g:1311:5: lv_events_2_0= rulePerfEvent
            {

            					newCompositeNode(grammarAccess.getPerfConfigAccess().getEventsPerfEventEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_33);
            lv_events_2_0=rulePerfEvent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getPerfConfigRule());
            					}
            					add(
            						current,
            						"events",
            						lv_events_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.PerfEvent");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:1328:3: (otherlv_3= ',' ( (lv_events_4_0= rulePerfEvent ) ) )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==34) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalMeasurementDSL.g:1329:4: otherlv_3= ',' ( (lv_events_4_0= rulePerfEvent ) )
            	    {
            	    otherlv_3=(Token)match(input,34,FOLLOW_32); 

            	    				newLeafNode(otherlv_3, grammarAccess.getPerfConfigAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMeasurementDSL.g:1333:4: ( (lv_events_4_0= rulePerfEvent ) )
            	    // InternalMeasurementDSL.g:1334:5: (lv_events_4_0= rulePerfEvent )
            	    {
            	    // InternalMeasurementDSL.g:1334:5: (lv_events_4_0= rulePerfEvent )
            	    // InternalMeasurementDSL.g:1335:6: lv_events_4_0= rulePerfEvent
            	    {

            	    						newCompositeNode(grammarAccess.getPerfConfigAccess().getEventsPerfEventEnumRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_33);
            	    lv_events_4_0=rulePerfEvent();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getPerfConfigRule());
            	    						}
            	    						add(
            	    							current,
            	    							"events",
            	    							lv_events_4_0,
            	    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.PerfEvent");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

            otherlv_5=(Token)match(input,36,FOLLOW_3); 

            			newLeafNode(otherlv_5, grammarAccess.getPerfConfigAccess().getIntervalKeyword_4());
            		
            otherlv_6=(Token)match(input,12,FOLLOW_34); 

            			newLeafNode(otherlv_6, grammarAccess.getPerfConfigAccess().getColonKeyword_5());
            		
            // InternalMeasurementDSL.g:1361:3: ( (lv_interval_7_0= RULE_INT ) )
            // InternalMeasurementDSL.g:1362:4: (lv_interval_7_0= RULE_INT )
            {
            // InternalMeasurementDSL.g:1362:4: (lv_interval_7_0= RULE_INT )
            // InternalMeasurementDSL.g:1363:5: lv_interval_7_0= RULE_INT
            {
            lv_interval_7_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_interval_7_0, grammarAccess.getPerfConfigAccess().getIntervalINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPerfConfigRule());
            					}
            					setWithLastConsumed(
            						current,
            						"interval",
            						lv_interval_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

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
    // $ANTLR end "rulePerfConfig"


    // $ANTLR start "entryRuleEETConfig"
    // InternalMeasurementDSL.g:1383:1: entryRuleEETConfig returns [EObject current=null] : iv_ruleEETConfig= ruleEETConfig EOF ;
    public final EObject entryRuleEETConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEETConfig = null;


        try {
            // InternalMeasurementDSL.g:1383:50: (iv_ruleEETConfig= ruleEETConfig EOF )
            // InternalMeasurementDSL.g:1384:2: iv_ruleEETConfig= ruleEETConfig EOF
            {
             newCompositeNode(grammarAccess.getEETConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEETConfig=ruleEETConfig();

            state._fsp--;

             current =iv_ruleEETConfig; 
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
    // $ANTLR end "entryRuleEETConfig"


    // $ANTLR start "ruleEETConfig"
    // InternalMeasurementDSL.g:1390:1: ruleEETConfig returns [EObject current=null] : ( (otherlv_0= 'firstValidValue' otherlv_1= ':' ( (lv_firstValidValue_2_0= RULE_INT ) ) )? (otherlv_3= 'lastValidValue' otherlv_4= ':' ( (lv_lastValidValue_5_0= RULE_INT ) ) )? (otherlv_6= 'components' otherlv_7= ':' ( (lv_components_8_0= ruleEETComponent ) ) (otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) ) )* )? ) ;
    public final EObject ruleEETConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_firstValidValue_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_lastValidValue_5_0=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Enumerator lv_components_8_0 = null;

        Enumerator lv_components_10_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1396:2: ( ( (otherlv_0= 'firstValidValue' otherlv_1= ':' ( (lv_firstValidValue_2_0= RULE_INT ) ) )? (otherlv_3= 'lastValidValue' otherlv_4= ':' ( (lv_lastValidValue_5_0= RULE_INT ) ) )? (otherlv_6= 'components' otherlv_7= ':' ( (lv_components_8_0= ruleEETComponent ) ) (otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) ) )* )? ) )
            // InternalMeasurementDSL.g:1397:2: ( (otherlv_0= 'firstValidValue' otherlv_1= ':' ( (lv_firstValidValue_2_0= RULE_INT ) ) )? (otherlv_3= 'lastValidValue' otherlv_4= ':' ( (lv_lastValidValue_5_0= RULE_INT ) ) )? (otherlv_6= 'components' otherlv_7= ':' ( (lv_components_8_0= ruleEETComponent ) ) (otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) ) )* )? )
            {
            // InternalMeasurementDSL.g:1397:2: ( (otherlv_0= 'firstValidValue' otherlv_1= ':' ( (lv_firstValidValue_2_0= RULE_INT ) ) )? (otherlv_3= 'lastValidValue' otherlv_4= ':' ( (lv_lastValidValue_5_0= RULE_INT ) ) )? (otherlv_6= 'components' otherlv_7= ':' ( (lv_components_8_0= ruleEETComponent ) ) (otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) ) )* )? )
            // InternalMeasurementDSL.g:1398:3: (otherlv_0= 'firstValidValue' otherlv_1= ':' ( (lv_firstValidValue_2_0= RULE_INT ) ) )? (otherlv_3= 'lastValidValue' otherlv_4= ':' ( (lv_lastValidValue_5_0= RULE_INT ) ) )? (otherlv_6= 'components' otherlv_7= ':' ( (lv_components_8_0= ruleEETComponent ) ) (otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) ) )* )?
            {
            // InternalMeasurementDSL.g:1398:3: (otherlv_0= 'firstValidValue' otherlv_1= ':' ( (lv_firstValidValue_2_0= RULE_INT ) ) )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==37) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalMeasurementDSL.g:1399:4: otherlv_0= 'firstValidValue' otherlv_1= ':' ( (lv_firstValidValue_2_0= RULE_INT ) )
                    {
                    otherlv_0=(Token)match(input,37,FOLLOW_3); 

                    				newLeafNode(otherlv_0, grammarAccess.getEETConfigAccess().getFirstValidValueKeyword_0_0());
                    			
                    otherlv_1=(Token)match(input,12,FOLLOW_34); 

                    				newLeafNode(otherlv_1, grammarAccess.getEETConfigAccess().getColonKeyword_0_1());
                    			
                    // InternalMeasurementDSL.g:1407:4: ( (lv_firstValidValue_2_0= RULE_INT ) )
                    // InternalMeasurementDSL.g:1408:5: (lv_firstValidValue_2_0= RULE_INT )
                    {
                    // InternalMeasurementDSL.g:1408:5: (lv_firstValidValue_2_0= RULE_INT )
                    // InternalMeasurementDSL.g:1409:6: lv_firstValidValue_2_0= RULE_INT
                    {
                    lv_firstValidValue_2_0=(Token)match(input,RULE_INT,FOLLOW_35); 

                    						newLeafNode(lv_firstValidValue_2_0, grammarAccess.getEETConfigAccess().getFirstValidValueINTTerminalRuleCall_0_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getEETConfigRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"firstValidValue",
                    							lv_firstValidValue_2_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalMeasurementDSL.g:1426:3: (otherlv_3= 'lastValidValue' otherlv_4= ':' ( (lv_lastValidValue_5_0= RULE_INT ) ) )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==38) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalMeasurementDSL.g:1427:4: otherlv_3= 'lastValidValue' otherlv_4= ':' ( (lv_lastValidValue_5_0= RULE_INT ) )
                    {
                    otherlv_3=(Token)match(input,38,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getEETConfigAccess().getLastValidValueKeyword_1_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_34); 

                    				newLeafNode(otherlv_4, grammarAccess.getEETConfigAccess().getColonKeyword_1_1());
                    			
                    // InternalMeasurementDSL.g:1435:4: ( (lv_lastValidValue_5_0= RULE_INT ) )
                    // InternalMeasurementDSL.g:1436:5: (lv_lastValidValue_5_0= RULE_INT )
                    {
                    // InternalMeasurementDSL.g:1436:5: (lv_lastValidValue_5_0= RULE_INT )
                    // InternalMeasurementDSL.g:1437:6: lv_lastValidValue_5_0= RULE_INT
                    {
                    lv_lastValidValue_5_0=(Token)match(input,RULE_INT,FOLLOW_36); 

                    						newLeafNode(lv_lastValidValue_5_0, grammarAccess.getEETConfigAccess().getLastValidValueINTTerminalRuleCall_1_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getEETConfigRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"lastValidValue",
                    							lv_lastValidValue_5_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalMeasurementDSL.g:1454:3: (otherlv_6= 'components' otherlv_7= ':' ( (lv_components_8_0= ruleEETComponent ) ) (otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) ) )* )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==39) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // InternalMeasurementDSL.g:1455:4: otherlv_6= 'components' otherlv_7= ':' ( (lv_components_8_0= ruleEETComponent ) ) (otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) ) )*
                    {
                    otherlv_6=(Token)match(input,39,FOLLOW_3); 

                    				newLeafNode(otherlv_6, grammarAccess.getEETConfigAccess().getComponentsKeyword_2_0());
                    			
                    otherlv_7=(Token)match(input,12,FOLLOW_37); 

                    				newLeafNode(otherlv_7, grammarAccess.getEETConfigAccess().getColonKeyword_2_1());
                    			
                    // InternalMeasurementDSL.g:1463:4: ( (lv_components_8_0= ruleEETComponent ) )
                    // InternalMeasurementDSL.g:1464:5: (lv_components_8_0= ruleEETComponent )
                    {
                    // InternalMeasurementDSL.g:1464:5: (lv_components_8_0= ruleEETComponent )
                    // InternalMeasurementDSL.g:1465:6: lv_components_8_0= ruleEETComponent
                    {

                    						newCompositeNode(grammarAccess.getEETConfigAccess().getComponentsEETComponentEnumRuleCall_2_2_0());
                    					
                    pushFollow(FOLLOW_31);
                    lv_components_8_0=ruleEETComponent();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEETConfigRule());
                    						}
                    						add(
                    							current,
                    							"components",
                    							lv_components_8_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.EETComponent");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalMeasurementDSL.g:1482:4: (otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) ) )*
                    loop21:
                    do {
                        int alt21=2;
                        int LA21_0 = input.LA(1);

                        if ( (LA21_0==34) ) {
                            alt21=1;
                        }


                        switch (alt21) {
                    	case 1 :
                    	    // InternalMeasurementDSL.g:1483:5: otherlv_9= ',' ( (lv_components_10_0= ruleEETComponent ) )
                    	    {
                    	    otherlv_9=(Token)match(input,34,FOLLOW_37); 

                    	    					newLeafNode(otherlv_9, grammarAccess.getEETConfigAccess().getCommaKeyword_2_3_0());
                    	    				
                    	    // InternalMeasurementDSL.g:1487:5: ( (lv_components_10_0= ruleEETComponent ) )
                    	    // InternalMeasurementDSL.g:1488:6: (lv_components_10_0= ruleEETComponent )
                    	    {
                    	    // InternalMeasurementDSL.g:1488:6: (lv_components_10_0= ruleEETComponent )
                    	    // InternalMeasurementDSL.g:1489:7: lv_components_10_0= ruleEETComponent
                    	    {

                    	    							newCompositeNode(grammarAccess.getEETConfigAccess().getComponentsEETComponentEnumRuleCall_2_3_1_0());
                    	    						
                    	    pushFollow(FOLLOW_31);
                    	    lv_components_10_0=ruleEETComponent();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getEETConfigRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"components",
                    	    								lv_components_10_0,
                    	    								"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.EETComponent");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop21;
                        }
                    } while (true);


                    }
                    break;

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
    // $ANTLR end "ruleEETConfig"


    // $ANTLR start "entryRuleIPGConfig"
    // InternalMeasurementDSL.g:1512:1: entryRuleIPGConfig returns [EObject current=null] : iv_ruleIPGConfig= ruleIPGConfig EOF ;
    public final EObject entryRuleIPGConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIPGConfig = null;


        try {
            // InternalMeasurementDSL.g:1512:50: (iv_ruleIPGConfig= ruleIPGConfig EOF )
            // InternalMeasurementDSL.g:1513:2: iv_ruleIPGConfig= ruleIPGConfig EOF
            {
             newCompositeNode(grammarAccess.getIPGConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIPGConfig=ruleIPGConfig();

            state._fsp--;

             current =iv_ruleIPGConfig; 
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
    // $ANTLR end "entryRuleIPGConfig"


    // $ANTLR start "ruleIPGConfig"
    // InternalMeasurementDSL.g:1519:1: ruleIPGConfig returns [EObject current=null] : (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleIPGEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleIPGEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) ;
    public final EObject ruleIPGConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token lv_interval_7_0=null;
        Enumerator lv_events_2_0 = null;

        Enumerator lv_events_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1525:2: ( (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleIPGEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleIPGEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) )
            // InternalMeasurementDSL.g:1526:2: (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleIPGEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleIPGEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            {
            // InternalMeasurementDSL.g:1526:2: (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleIPGEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleIPGEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            // InternalMeasurementDSL.g:1527:3: otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleIPGEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleIPGEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,35,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getIPGConfigAccess().getEventsKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_38); 

            			newLeafNode(otherlv_1, grammarAccess.getIPGConfigAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:1535:3: ( (lv_events_2_0= ruleIPGEvent ) )
            // InternalMeasurementDSL.g:1536:4: (lv_events_2_0= ruleIPGEvent )
            {
            // InternalMeasurementDSL.g:1536:4: (lv_events_2_0= ruleIPGEvent )
            // InternalMeasurementDSL.g:1537:5: lv_events_2_0= ruleIPGEvent
            {

            					newCompositeNode(grammarAccess.getIPGConfigAccess().getEventsIPGEventEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_33);
            lv_events_2_0=ruleIPGEvent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getIPGConfigRule());
            					}
            					add(
            						current,
            						"events",
            						lv_events_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.IPGEvent");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:1554:3: (otherlv_3= ',' ( (lv_events_4_0= ruleIPGEvent ) ) )*
            loop23:
            do {
                int alt23=2;
                int LA23_0 = input.LA(1);

                if ( (LA23_0==34) ) {
                    alt23=1;
                }


                switch (alt23) {
            	case 1 :
            	    // InternalMeasurementDSL.g:1555:4: otherlv_3= ',' ( (lv_events_4_0= ruleIPGEvent ) )
            	    {
            	    otherlv_3=(Token)match(input,34,FOLLOW_38); 

            	    				newLeafNode(otherlv_3, grammarAccess.getIPGConfigAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMeasurementDSL.g:1559:4: ( (lv_events_4_0= ruleIPGEvent ) )
            	    // InternalMeasurementDSL.g:1560:5: (lv_events_4_0= ruleIPGEvent )
            	    {
            	    // InternalMeasurementDSL.g:1560:5: (lv_events_4_0= ruleIPGEvent )
            	    // InternalMeasurementDSL.g:1561:6: lv_events_4_0= ruleIPGEvent
            	    {

            	    						newCompositeNode(grammarAccess.getIPGConfigAccess().getEventsIPGEventEnumRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_33);
            	    lv_events_4_0=ruleIPGEvent();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getIPGConfigRule());
            	    						}
            	    						add(
            	    							current,
            	    							"events",
            	    							lv_events_4_0,
            	    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.IPGEvent");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop23;
                }
            } while (true);

            otherlv_5=(Token)match(input,36,FOLLOW_3); 

            			newLeafNode(otherlv_5, grammarAccess.getIPGConfigAccess().getIntervalKeyword_4());
            		
            otherlv_6=(Token)match(input,12,FOLLOW_34); 

            			newLeafNode(otherlv_6, grammarAccess.getIPGConfigAccess().getColonKeyword_5());
            		
            // InternalMeasurementDSL.g:1587:3: ( (lv_interval_7_0= RULE_INT ) )
            // InternalMeasurementDSL.g:1588:4: (lv_interval_7_0= RULE_INT )
            {
            // InternalMeasurementDSL.g:1588:4: (lv_interval_7_0= RULE_INT )
            // InternalMeasurementDSL.g:1589:5: lv_interval_7_0= RULE_INT
            {
            lv_interval_7_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_interval_7_0, grammarAccess.getIPGConfigAccess().getIntervalINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getIPGConfigRule());
            					}
            					setWithLastConsumed(
            						current,
            						"interval",
            						lv_interval_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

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
    // $ANTLR end "ruleIPGConfig"


    // $ANTLR start "entryRuleRAPLConfig"
    // InternalMeasurementDSL.g:1609:1: entryRuleRAPLConfig returns [EObject current=null] : iv_ruleRAPLConfig= ruleRAPLConfig EOF ;
    public final EObject entryRuleRAPLConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRAPLConfig = null;


        try {
            // InternalMeasurementDSL.g:1609:51: (iv_ruleRAPLConfig= ruleRAPLConfig EOF )
            // InternalMeasurementDSL.g:1610:2: iv_ruleRAPLConfig= ruleRAPLConfig EOF
            {
             newCompositeNode(grammarAccess.getRAPLConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRAPLConfig=ruleRAPLConfig();

            state._fsp--;

             current =iv_ruleRAPLConfig; 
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
    // $ANTLR end "entryRuleRAPLConfig"


    // $ANTLR start "ruleRAPLConfig"
    // InternalMeasurementDSL.g:1616:1: ruleRAPLConfig returns [EObject current=null] : (otherlv_0= 'domains' otherlv_1= ':' ( (lv_domains_2_0= ruleRAPLDomain ) ) (otherlv_3= ',' ( (lv_domains_4_0= ruleRAPLDomain ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) ;
    public final EObject ruleRAPLConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token lv_interval_7_0=null;
        Enumerator lv_domains_2_0 = null;

        Enumerator lv_domains_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1622:2: ( (otherlv_0= 'domains' otherlv_1= ':' ( (lv_domains_2_0= ruleRAPLDomain ) ) (otherlv_3= ',' ( (lv_domains_4_0= ruleRAPLDomain ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) )
            // InternalMeasurementDSL.g:1623:2: (otherlv_0= 'domains' otherlv_1= ':' ( (lv_domains_2_0= ruleRAPLDomain ) ) (otherlv_3= ',' ( (lv_domains_4_0= ruleRAPLDomain ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            {
            // InternalMeasurementDSL.g:1623:2: (otherlv_0= 'domains' otherlv_1= ':' ( (lv_domains_2_0= ruleRAPLDomain ) ) (otherlv_3= ',' ( (lv_domains_4_0= ruleRAPLDomain ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            // InternalMeasurementDSL.g:1624:3: otherlv_0= 'domains' otherlv_1= ':' ( (lv_domains_2_0= ruleRAPLDomain ) ) (otherlv_3= ',' ( (lv_domains_4_0= ruleRAPLDomain ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,40,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getRAPLConfigAccess().getDomainsKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_39); 

            			newLeafNode(otherlv_1, grammarAccess.getRAPLConfigAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:1632:3: ( (lv_domains_2_0= ruleRAPLDomain ) )
            // InternalMeasurementDSL.g:1633:4: (lv_domains_2_0= ruleRAPLDomain )
            {
            // InternalMeasurementDSL.g:1633:4: (lv_domains_2_0= ruleRAPLDomain )
            // InternalMeasurementDSL.g:1634:5: lv_domains_2_0= ruleRAPLDomain
            {

            					newCompositeNode(grammarAccess.getRAPLConfigAccess().getDomainsRAPLDomainEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_33);
            lv_domains_2_0=ruleRAPLDomain();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRAPLConfigRule());
            					}
            					add(
            						current,
            						"domains",
            						lv_domains_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.RAPLDomain");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:1651:3: (otherlv_3= ',' ( (lv_domains_4_0= ruleRAPLDomain ) ) )*
            loop24:
            do {
                int alt24=2;
                int LA24_0 = input.LA(1);

                if ( (LA24_0==34) ) {
                    alt24=1;
                }


                switch (alt24) {
            	case 1 :
            	    // InternalMeasurementDSL.g:1652:4: otherlv_3= ',' ( (lv_domains_4_0= ruleRAPLDomain ) )
            	    {
            	    otherlv_3=(Token)match(input,34,FOLLOW_39); 

            	    				newLeafNode(otherlv_3, grammarAccess.getRAPLConfigAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMeasurementDSL.g:1656:4: ( (lv_domains_4_0= ruleRAPLDomain ) )
            	    // InternalMeasurementDSL.g:1657:5: (lv_domains_4_0= ruleRAPLDomain )
            	    {
            	    // InternalMeasurementDSL.g:1657:5: (lv_domains_4_0= ruleRAPLDomain )
            	    // InternalMeasurementDSL.g:1658:6: lv_domains_4_0= ruleRAPLDomain
            	    {

            	    						newCompositeNode(grammarAccess.getRAPLConfigAccess().getDomainsRAPLDomainEnumRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_33);
            	    lv_domains_4_0=ruleRAPLDomain();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getRAPLConfigRule());
            	    						}
            	    						add(
            	    							current,
            	    							"domains",
            	    							lv_domains_4_0,
            	    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.RAPLDomain");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop24;
                }
            } while (true);

            otherlv_5=(Token)match(input,36,FOLLOW_3); 

            			newLeafNode(otherlv_5, grammarAccess.getRAPLConfigAccess().getIntervalKeyword_4());
            		
            otherlv_6=(Token)match(input,12,FOLLOW_34); 

            			newLeafNode(otherlv_6, grammarAccess.getRAPLConfigAccess().getColonKeyword_5());
            		
            // InternalMeasurementDSL.g:1684:3: ( (lv_interval_7_0= RULE_INT ) )
            // InternalMeasurementDSL.g:1685:4: (lv_interval_7_0= RULE_INT )
            {
            // InternalMeasurementDSL.g:1685:4: (lv_interval_7_0= RULE_INT )
            // InternalMeasurementDSL.g:1686:5: lv_interval_7_0= RULE_INT
            {
            lv_interval_7_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_interval_7_0, grammarAccess.getRAPLConfigAccess().getIntervalINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRAPLConfigRule());
            					}
            					setWithLastConsumed(
            						current,
            						"interval",
            						lv_interval_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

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
    // $ANTLR end "ruleRAPLConfig"


    // $ANTLR start "entryRuleNvidiaConfig"
    // InternalMeasurementDSL.g:1706:1: entryRuleNvidiaConfig returns [EObject current=null] : iv_ruleNvidiaConfig= ruleNvidiaConfig EOF ;
    public final EObject entryRuleNvidiaConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNvidiaConfig = null;


        try {
            // InternalMeasurementDSL.g:1706:53: (iv_ruleNvidiaConfig= ruleNvidiaConfig EOF )
            // InternalMeasurementDSL.g:1707:2: iv_ruleNvidiaConfig= ruleNvidiaConfig EOF
            {
             newCompositeNode(grammarAccess.getNvidiaConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNvidiaConfig=ruleNvidiaConfig();

            state._fsp--;

             current =iv_ruleNvidiaConfig; 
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
    // $ANTLR end "entryRuleNvidiaConfig"


    // $ANTLR start "ruleNvidiaConfig"
    // InternalMeasurementDSL.g:1713:1: ruleNvidiaConfig returns [EObject current=null] : (otherlv_0= 'gpuMetrics' otherlv_1= ':' ( (lv_gpuMetrics_2_0= ruleNvidiaMetric ) ) (otherlv_3= ',' ( (lv_gpuMetrics_4_0= ruleNvidiaMetric ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) ;
    public final EObject ruleNvidiaConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token lv_interval_7_0=null;
        Enumerator lv_gpuMetrics_2_0 = null;

        Enumerator lv_gpuMetrics_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1719:2: ( (otherlv_0= 'gpuMetrics' otherlv_1= ':' ( (lv_gpuMetrics_2_0= ruleNvidiaMetric ) ) (otherlv_3= ',' ( (lv_gpuMetrics_4_0= ruleNvidiaMetric ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) )
            // InternalMeasurementDSL.g:1720:2: (otherlv_0= 'gpuMetrics' otherlv_1= ':' ( (lv_gpuMetrics_2_0= ruleNvidiaMetric ) ) (otherlv_3= ',' ( (lv_gpuMetrics_4_0= ruleNvidiaMetric ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            {
            // InternalMeasurementDSL.g:1720:2: (otherlv_0= 'gpuMetrics' otherlv_1= ':' ( (lv_gpuMetrics_2_0= ruleNvidiaMetric ) ) (otherlv_3= ',' ( (lv_gpuMetrics_4_0= ruleNvidiaMetric ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            // InternalMeasurementDSL.g:1721:3: otherlv_0= 'gpuMetrics' otherlv_1= ':' ( (lv_gpuMetrics_2_0= ruleNvidiaMetric ) ) (otherlv_3= ',' ( (lv_gpuMetrics_4_0= ruleNvidiaMetric ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,41,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getNvidiaConfigAccess().getGpuMetricsKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_40); 

            			newLeafNode(otherlv_1, grammarAccess.getNvidiaConfigAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:1729:3: ( (lv_gpuMetrics_2_0= ruleNvidiaMetric ) )
            // InternalMeasurementDSL.g:1730:4: (lv_gpuMetrics_2_0= ruleNvidiaMetric )
            {
            // InternalMeasurementDSL.g:1730:4: (lv_gpuMetrics_2_0= ruleNvidiaMetric )
            // InternalMeasurementDSL.g:1731:5: lv_gpuMetrics_2_0= ruleNvidiaMetric
            {

            					newCompositeNode(grammarAccess.getNvidiaConfigAccess().getGpuMetricsNvidiaMetricEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_33);
            lv_gpuMetrics_2_0=ruleNvidiaMetric();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getNvidiaConfigRule());
            					}
            					add(
            						current,
            						"gpuMetrics",
            						lv_gpuMetrics_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.NvidiaMetric");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:1748:3: (otherlv_3= ',' ( (lv_gpuMetrics_4_0= ruleNvidiaMetric ) ) )*
            loop25:
            do {
                int alt25=2;
                int LA25_0 = input.LA(1);

                if ( (LA25_0==34) ) {
                    alt25=1;
                }


                switch (alt25) {
            	case 1 :
            	    // InternalMeasurementDSL.g:1749:4: otherlv_3= ',' ( (lv_gpuMetrics_4_0= ruleNvidiaMetric ) )
            	    {
            	    otherlv_3=(Token)match(input,34,FOLLOW_40); 

            	    				newLeafNode(otherlv_3, grammarAccess.getNvidiaConfigAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMeasurementDSL.g:1753:4: ( (lv_gpuMetrics_4_0= ruleNvidiaMetric ) )
            	    // InternalMeasurementDSL.g:1754:5: (lv_gpuMetrics_4_0= ruleNvidiaMetric )
            	    {
            	    // InternalMeasurementDSL.g:1754:5: (lv_gpuMetrics_4_0= ruleNvidiaMetric )
            	    // InternalMeasurementDSL.g:1755:6: lv_gpuMetrics_4_0= ruleNvidiaMetric
            	    {

            	    						newCompositeNode(grammarAccess.getNvidiaConfigAccess().getGpuMetricsNvidiaMetricEnumRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_33);
            	    lv_gpuMetrics_4_0=ruleNvidiaMetric();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getNvidiaConfigRule());
            	    						}
            	    						add(
            	    							current,
            	    							"gpuMetrics",
            	    							lv_gpuMetrics_4_0,
            	    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.NvidiaMetric");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop25;
                }
            } while (true);

            otherlv_5=(Token)match(input,36,FOLLOW_3); 

            			newLeafNode(otherlv_5, grammarAccess.getNvidiaConfigAccess().getIntervalKeyword_4());
            		
            otherlv_6=(Token)match(input,12,FOLLOW_34); 

            			newLeafNode(otherlv_6, grammarAccess.getNvidiaConfigAccess().getColonKeyword_5());
            		
            // InternalMeasurementDSL.g:1781:3: ( (lv_interval_7_0= RULE_INT ) )
            // InternalMeasurementDSL.g:1782:4: (lv_interval_7_0= RULE_INT )
            {
            // InternalMeasurementDSL.g:1782:4: (lv_interval_7_0= RULE_INT )
            // InternalMeasurementDSL.g:1783:5: lv_interval_7_0= RULE_INT
            {
            lv_interval_7_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_interval_7_0, grammarAccess.getNvidiaConfigAccess().getIntervalINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getNvidiaConfigRule());
            					}
            					setWithLastConsumed(
            						current,
            						"interval",
            						lv_interval_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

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
    // $ANTLR end "ruleNvidiaConfig"


    // $ANTLR start "entryRuleLIKWIDConfig"
    // InternalMeasurementDSL.g:1803:1: entryRuleLIKWIDConfig returns [EObject current=null] : iv_ruleLIKWIDConfig= ruleLIKWIDConfig EOF ;
    public final EObject entryRuleLIKWIDConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLIKWIDConfig = null;


        try {
            // InternalMeasurementDSL.g:1803:53: (iv_ruleLIKWIDConfig= ruleLIKWIDConfig EOF )
            // InternalMeasurementDSL.g:1804:2: iv_ruleLIKWIDConfig= ruleLIKWIDConfig EOF
            {
             newCompositeNode(grammarAccess.getLIKWIDConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLIKWIDConfig=ruleLIKWIDConfig();

            state._fsp--;

             current =iv_ruleLIKWIDConfig; 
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
    // $ANTLR end "entryRuleLIKWIDConfig"


    // $ANTLR start "ruleLIKWIDConfig"
    // InternalMeasurementDSL.g:1810:1: ruleLIKWIDConfig returns [EObject current=null] : (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleLIKWIDEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleLIKWIDEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) ;
    public final EObject ruleLIKWIDConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token lv_interval_7_0=null;
        Enumerator lv_events_2_0 = null;

        Enumerator lv_events_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1816:2: ( (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleLIKWIDEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleLIKWIDEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) )
            // InternalMeasurementDSL.g:1817:2: (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleLIKWIDEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleLIKWIDEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            {
            // InternalMeasurementDSL.g:1817:2: (otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleLIKWIDEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleLIKWIDEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            // InternalMeasurementDSL.g:1818:3: otherlv_0= 'events' otherlv_1= ':' ( (lv_events_2_0= ruleLIKWIDEvent ) ) (otherlv_3= ',' ( (lv_events_4_0= ruleLIKWIDEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,35,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getLIKWIDConfigAccess().getEventsKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_41); 

            			newLeafNode(otherlv_1, grammarAccess.getLIKWIDConfigAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:1826:3: ( (lv_events_2_0= ruleLIKWIDEvent ) )
            // InternalMeasurementDSL.g:1827:4: (lv_events_2_0= ruleLIKWIDEvent )
            {
            // InternalMeasurementDSL.g:1827:4: (lv_events_2_0= ruleLIKWIDEvent )
            // InternalMeasurementDSL.g:1828:5: lv_events_2_0= ruleLIKWIDEvent
            {

            					newCompositeNode(grammarAccess.getLIKWIDConfigAccess().getEventsLIKWIDEventEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_33);
            lv_events_2_0=ruleLIKWIDEvent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLIKWIDConfigRule());
            					}
            					add(
            						current,
            						"events",
            						lv_events_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.LIKWIDEvent");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:1845:3: (otherlv_3= ',' ( (lv_events_4_0= ruleLIKWIDEvent ) ) )*
            loop26:
            do {
                int alt26=2;
                int LA26_0 = input.LA(1);

                if ( (LA26_0==34) ) {
                    alt26=1;
                }


                switch (alt26) {
            	case 1 :
            	    // InternalMeasurementDSL.g:1846:4: otherlv_3= ',' ( (lv_events_4_0= ruleLIKWIDEvent ) )
            	    {
            	    otherlv_3=(Token)match(input,34,FOLLOW_41); 

            	    				newLeafNode(otherlv_3, grammarAccess.getLIKWIDConfigAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMeasurementDSL.g:1850:4: ( (lv_events_4_0= ruleLIKWIDEvent ) )
            	    // InternalMeasurementDSL.g:1851:5: (lv_events_4_0= ruleLIKWIDEvent )
            	    {
            	    // InternalMeasurementDSL.g:1851:5: (lv_events_4_0= ruleLIKWIDEvent )
            	    // InternalMeasurementDSL.g:1852:6: lv_events_4_0= ruleLIKWIDEvent
            	    {

            	    						newCompositeNode(grammarAccess.getLIKWIDConfigAccess().getEventsLIKWIDEventEnumRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_33);
            	    lv_events_4_0=ruleLIKWIDEvent();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getLIKWIDConfigRule());
            	    						}
            	    						add(
            	    							current,
            	    							"events",
            	    							lv_events_4_0,
            	    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.LIKWIDEvent");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop26;
                }
            } while (true);

            otherlv_5=(Token)match(input,36,FOLLOW_3); 

            			newLeafNode(otherlv_5, grammarAccess.getLIKWIDConfigAccess().getIntervalKeyword_4());
            		
            otherlv_6=(Token)match(input,12,FOLLOW_34); 

            			newLeafNode(otherlv_6, grammarAccess.getLIKWIDConfigAccess().getColonKeyword_5());
            		
            // InternalMeasurementDSL.g:1878:3: ( (lv_interval_7_0= RULE_INT ) )
            // InternalMeasurementDSL.g:1879:4: (lv_interval_7_0= RULE_INT )
            {
            // InternalMeasurementDSL.g:1879:4: (lv_interval_7_0= RULE_INT )
            // InternalMeasurementDSL.g:1880:5: lv_interval_7_0= RULE_INT
            {
            lv_interval_7_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_interval_7_0, grammarAccess.getLIKWIDConfigAccess().getIntervalINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLIKWIDConfigRule());
            					}
            					setWithLastConsumed(
            						current,
            						"interval",
            						lv_interval_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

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
    // $ANTLR end "ruleLIKWIDConfig"


    // $ANTLR start "entryRulePCMConfig"
    // InternalMeasurementDSL.g:1900:1: entryRulePCMConfig returns [EObject current=null] : iv_rulePCMConfig= rulePCMConfig EOF ;
    public final EObject entryRulePCMConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePCMConfig = null;


        try {
            // InternalMeasurementDSL.g:1900:50: (iv_rulePCMConfig= rulePCMConfig EOF )
            // InternalMeasurementDSL.g:1901:2: iv_rulePCMConfig= rulePCMConfig EOF
            {
             newCompositeNode(grammarAccess.getPCMConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePCMConfig=rulePCMConfig();

            state._fsp--;

             current =iv_rulePCMConfig; 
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
    // $ANTLR end "entryRulePCMConfig"


    // $ANTLR start "rulePCMConfig"
    // InternalMeasurementDSL.g:1907:1: rulePCMConfig returns [EObject current=null] : (otherlv_0= 'counters' otherlv_1= ':' ( (lv_counters_2_0= rulePCMEvent ) ) (otherlv_3= ',' ( (lv_counters_4_0= rulePCMEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) ;
    public final EObject rulePCMConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token lv_interval_7_0=null;
        Enumerator lv_counters_2_0 = null;

        Enumerator lv_counters_4_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:1913:2: ( (otherlv_0= 'counters' otherlv_1= ':' ( (lv_counters_2_0= rulePCMEvent ) ) (otherlv_3= ',' ( (lv_counters_4_0= rulePCMEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) ) )
            // InternalMeasurementDSL.g:1914:2: (otherlv_0= 'counters' otherlv_1= ':' ( (lv_counters_2_0= rulePCMEvent ) ) (otherlv_3= ',' ( (lv_counters_4_0= rulePCMEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            {
            // InternalMeasurementDSL.g:1914:2: (otherlv_0= 'counters' otherlv_1= ':' ( (lv_counters_2_0= rulePCMEvent ) ) (otherlv_3= ',' ( (lv_counters_4_0= rulePCMEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) ) )
            // InternalMeasurementDSL.g:1915:3: otherlv_0= 'counters' otherlv_1= ':' ( (lv_counters_2_0= rulePCMEvent ) ) (otherlv_3= ',' ( (lv_counters_4_0= rulePCMEvent ) ) )* otherlv_5= 'interval' otherlv_6= ':' ( (lv_interval_7_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,42,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getPCMConfigAccess().getCountersKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_42); 

            			newLeafNode(otherlv_1, grammarAccess.getPCMConfigAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:1923:3: ( (lv_counters_2_0= rulePCMEvent ) )
            // InternalMeasurementDSL.g:1924:4: (lv_counters_2_0= rulePCMEvent )
            {
            // InternalMeasurementDSL.g:1924:4: (lv_counters_2_0= rulePCMEvent )
            // InternalMeasurementDSL.g:1925:5: lv_counters_2_0= rulePCMEvent
            {

            					newCompositeNode(grammarAccess.getPCMConfigAccess().getCountersPCMEventEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_33);
            lv_counters_2_0=rulePCMEvent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getPCMConfigRule());
            					}
            					add(
            						current,
            						"counters",
            						lv_counters_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.PCMEvent");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:1942:3: (otherlv_3= ',' ( (lv_counters_4_0= rulePCMEvent ) ) )*
            loop27:
            do {
                int alt27=2;
                int LA27_0 = input.LA(1);

                if ( (LA27_0==34) ) {
                    alt27=1;
                }


                switch (alt27) {
            	case 1 :
            	    // InternalMeasurementDSL.g:1943:4: otherlv_3= ',' ( (lv_counters_4_0= rulePCMEvent ) )
            	    {
            	    otherlv_3=(Token)match(input,34,FOLLOW_42); 

            	    				newLeafNode(otherlv_3, grammarAccess.getPCMConfigAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalMeasurementDSL.g:1947:4: ( (lv_counters_4_0= rulePCMEvent ) )
            	    // InternalMeasurementDSL.g:1948:5: (lv_counters_4_0= rulePCMEvent )
            	    {
            	    // InternalMeasurementDSL.g:1948:5: (lv_counters_4_0= rulePCMEvent )
            	    // InternalMeasurementDSL.g:1949:6: lv_counters_4_0= rulePCMEvent
            	    {

            	    						newCompositeNode(grammarAccess.getPCMConfigAccess().getCountersPCMEventEnumRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_33);
            	    lv_counters_4_0=rulePCMEvent();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getPCMConfigRule());
            	    						}
            	    						add(
            	    							current,
            	    							"counters",
            	    							lv_counters_4_0,
            	    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.PCMEvent");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop27;
                }
            } while (true);

            otherlv_5=(Token)match(input,36,FOLLOW_3); 

            			newLeafNode(otherlv_5, grammarAccess.getPCMConfigAccess().getIntervalKeyword_4());
            		
            otherlv_6=(Token)match(input,12,FOLLOW_34); 

            			newLeafNode(otherlv_6, grammarAccess.getPCMConfigAccess().getColonKeyword_5());
            		
            // InternalMeasurementDSL.g:1975:3: ( (lv_interval_7_0= RULE_INT ) )
            // InternalMeasurementDSL.g:1976:4: (lv_interval_7_0= RULE_INT )
            {
            // InternalMeasurementDSL.g:1976:4: (lv_interval_7_0= RULE_INT )
            // InternalMeasurementDSL.g:1977:5: lv_interval_7_0= RULE_INT
            {
            lv_interval_7_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_interval_7_0, grammarAccess.getPCMConfigAccess().getIntervalINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPCMConfigRule());
            					}
            					setWithLastConsumed(
            						current,
            						"interval",
            						lv_interval_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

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
    // $ANTLR end "rulePCMConfig"


    // $ANTLR start "entryRuleHow"
    // InternalMeasurementDSL.g:1997:1: entryRuleHow returns [EObject current=null] : iv_ruleHow= ruleHow EOF ;
    public final EObject entryRuleHow() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHow = null;


        try {
            // InternalMeasurementDSL.g:1997:44: (iv_ruleHow= ruleHow EOF )
            // InternalMeasurementDSL.g:1998:2: iv_ruleHow= ruleHow EOF
            {
             newCompositeNode(grammarAccess.getHowRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHow=ruleHow();

            state._fsp--;

             current =iv_ruleHow; 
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
    // $ANTLR end "entryRuleHow"


    // $ANTLR start "ruleHow"
    // InternalMeasurementDSL.g:2004:1: ruleHow returns [EObject current=null] : (otherlv_0= 'how' otherlv_1= ':' otherlv_2= 'repetitions' otherlv_3= ':' ( (lv_repetitions_4_0= RULE_INT ) ) otherlv_5= 'baseline' otherlv_6= ':' ( (lv_baseline_7_0= ruleBOOLEAN ) ) ) ;
    public final EObject ruleHow() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_repetitions_4_0=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        AntlrDatatypeRuleToken lv_baseline_7_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:2010:2: ( (otherlv_0= 'how' otherlv_1= ':' otherlv_2= 'repetitions' otherlv_3= ':' ( (lv_repetitions_4_0= RULE_INT ) ) otherlv_5= 'baseline' otherlv_6= ':' ( (lv_baseline_7_0= ruleBOOLEAN ) ) ) )
            // InternalMeasurementDSL.g:2011:2: (otherlv_0= 'how' otherlv_1= ':' otherlv_2= 'repetitions' otherlv_3= ':' ( (lv_repetitions_4_0= RULE_INT ) ) otherlv_5= 'baseline' otherlv_6= ':' ( (lv_baseline_7_0= ruleBOOLEAN ) ) )
            {
            // InternalMeasurementDSL.g:2011:2: (otherlv_0= 'how' otherlv_1= ':' otherlv_2= 'repetitions' otherlv_3= ':' ( (lv_repetitions_4_0= RULE_INT ) ) otherlv_5= 'baseline' otherlv_6= ':' ( (lv_baseline_7_0= ruleBOOLEAN ) ) )
            // InternalMeasurementDSL.g:2012:3: otherlv_0= 'how' otherlv_1= ':' otherlv_2= 'repetitions' otherlv_3= ':' ( (lv_repetitions_4_0= RULE_INT ) ) otherlv_5= 'baseline' otherlv_6= ':' ( (lv_baseline_7_0= ruleBOOLEAN ) )
            {
            otherlv_0=(Token)match(input,43,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getHowAccess().getHowKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_43); 

            			newLeafNode(otherlv_1, grammarAccess.getHowAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,44,FOLLOW_3); 

            			newLeafNode(otherlv_2, grammarAccess.getHowAccess().getRepetitionsKeyword_2());
            		
            otherlv_3=(Token)match(input,12,FOLLOW_34); 

            			newLeafNode(otherlv_3, grammarAccess.getHowAccess().getColonKeyword_3());
            		
            // InternalMeasurementDSL.g:2028:3: ( (lv_repetitions_4_0= RULE_INT ) )
            // InternalMeasurementDSL.g:2029:4: (lv_repetitions_4_0= RULE_INT )
            {
            // InternalMeasurementDSL.g:2029:4: (lv_repetitions_4_0= RULE_INT )
            // InternalMeasurementDSL.g:2030:5: lv_repetitions_4_0= RULE_INT
            {
            lv_repetitions_4_0=(Token)match(input,RULE_INT,FOLLOW_44); 

            					newLeafNode(lv_repetitions_4_0, grammarAccess.getHowAccess().getRepetitionsINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getHowRule());
            					}
            					setWithLastConsumed(
            						current,
            						"repetitions",
            						lv_repetitions_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,45,FOLLOW_3); 

            			newLeafNode(otherlv_5, grammarAccess.getHowAccess().getBaselineKeyword_5());
            		
            otherlv_6=(Token)match(input,12,FOLLOW_30); 

            			newLeafNode(otherlv_6, grammarAccess.getHowAccess().getColonKeyword_6());
            		
            // InternalMeasurementDSL.g:2054:3: ( (lv_baseline_7_0= ruleBOOLEAN ) )
            // InternalMeasurementDSL.g:2055:4: (lv_baseline_7_0= ruleBOOLEAN )
            {
            // InternalMeasurementDSL.g:2055:4: (lv_baseline_7_0= ruleBOOLEAN )
            // InternalMeasurementDSL.g:2056:5: lv_baseline_7_0= ruleBOOLEAN
            {

            					newCompositeNode(grammarAccess.getHowAccess().getBaselineBOOLEANParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_2);
            lv_baseline_7_0=ruleBOOLEAN();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHowRule());
            					}
            					set(
            						current,
            						"baseline",
            						lv_baseline_7_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.BOOLEAN");
            					afterParserOrEnumRuleCall();
            				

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
    // $ANTLR end "ruleHow"


    // $ANTLR start "entryRuleWhat"
    // InternalMeasurementDSL.g:2077:1: entryRuleWhat returns [EObject current=null] : iv_ruleWhat= ruleWhat EOF ;
    public final EObject entryRuleWhat() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWhat = null;


        try {
            // InternalMeasurementDSL.g:2077:45: (iv_ruleWhat= ruleWhat EOF )
            // InternalMeasurementDSL.g:2078:2: iv_ruleWhat= ruleWhat EOF
            {
             newCompositeNode(grammarAccess.getWhatRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWhat=ruleWhat();

            state._fsp--;

             current =iv_ruleWhat; 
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
    // $ANTLR end "entryRuleWhat"


    // $ANTLR start "ruleWhat"
    // InternalMeasurementDSL.g:2084:1: ruleWhat returns [EObject current=null] : (otherlv_0= 'what' otherlv_1= ':' ( (otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+ ) | (otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+ ) ) ) ;
    public final EObject ruleWhat() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        EObject lv_jobs_4_0 = null;

        EObject lv_stages_7_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:2090:2: ( (otherlv_0= 'what' otherlv_1= ':' ( (otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+ ) | (otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+ ) ) ) )
            // InternalMeasurementDSL.g:2091:2: (otherlv_0= 'what' otherlv_1= ':' ( (otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+ ) | (otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+ ) ) )
            {
            // InternalMeasurementDSL.g:2091:2: (otherlv_0= 'what' otherlv_1= ':' ( (otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+ ) | (otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+ ) ) )
            // InternalMeasurementDSL.g:2092:3: otherlv_0= 'what' otherlv_1= ':' ( (otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+ ) | (otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+ ) )
            {
            otherlv_0=(Token)match(input,46,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getWhatAccess().getWhatKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_45); 

            			newLeafNode(otherlv_1, grammarAccess.getWhatAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:2100:3: ( (otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+ ) | (otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+ ) )
            int alt30=2;
            int LA30_0 = input.LA(1);

            if ( (LA30_0==47) ) {
                alt30=1;
            }
            else if ( (LA30_0==48) ) {
                alt30=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 30, 0, input);

                throw nvae;
            }
            switch (alt30) {
                case 1 :
                    // InternalMeasurementDSL.g:2101:4: (otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+ )
                    {
                    // InternalMeasurementDSL.g:2101:4: (otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+ )
                    // InternalMeasurementDSL.g:2102:5: otherlv_2= 'jobs' otherlv_3= ':' ( (lv_jobs_4_0= ruleJob ) )+
                    {
                    otherlv_2=(Token)match(input,47,FOLLOW_3); 

                    					newLeafNode(otherlv_2, grammarAccess.getWhatAccess().getJobsKeyword_2_0_0());
                    				
                    otherlv_3=(Token)match(input,12,FOLLOW_46); 

                    					newLeafNode(otherlv_3, grammarAccess.getWhatAccess().getColonKeyword_2_0_1());
                    				
                    // InternalMeasurementDSL.g:2110:5: ( (lv_jobs_4_0= ruleJob ) )+
                    int cnt28=0;
                    loop28:
                    do {
                        int alt28=2;
                        int LA28_0 = input.LA(1);

                        if ( (LA28_0==50) ) {
                            alt28=1;
                        }


                        switch (alt28) {
                    	case 1 :
                    	    // InternalMeasurementDSL.g:2111:6: (lv_jobs_4_0= ruleJob )
                    	    {
                    	    // InternalMeasurementDSL.g:2111:6: (lv_jobs_4_0= ruleJob )
                    	    // InternalMeasurementDSL.g:2112:7: lv_jobs_4_0= ruleJob
                    	    {

                    	    							newCompositeNode(grammarAccess.getWhatAccess().getJobsJobParserRuleCall_2_0_2_0());
                    	    						
                    	    pushFollow(FOLLOW_47);
                    	    lv_jobs_4_0=ruleJob();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getWhatRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"jobs",
                    	    								lv_jobs_4_0,
                    	    								"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Job");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    if ( cnt28 >= 1 ) break loop28;
                                EarlyExitException eee =
                                    new EarlyExitException(28, input);
                                throw eee;
                        }
                        cnt28++;
                    } while (true);


                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2131:4: (otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+ )
                    {
                    // InternalMeasurementDSL.g:2131:4: (otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+ )
                    // InternalMeasurementDSL.g:2132:5: otherlv_5= 'stages' otherlv_6= ':' ( (lv_stages_7_0= ruleStage ) )+
                    {
                    otherlv_5=(Token)match(input,48,FOLLOW_3); 

                    					newLeafNode(otherlv_5, grammarAccess.getWhatAccess().getStagesKeyword_2_1_0());
                    				
                    otherlv_6=(Token)match(input,12,FOLLOW_48); 

                    					newLeafNode(otherlv_6, grammarAccess.getWhatAccess().getColonKeyword_2_1_1());
                    				
                    // InternalMeasurementDSL.g:2140:5: ( (lv_stages_7_0= ruleStage ) )+
                    int cnt29=0;
                    loop29:
                    do {
                        int alt29=2;
                        int LA29_0 = input.LA(1);

                        if ( (LA29_0==49) ) {
                            alt29=1;
                        }


                        switch (alt29) {
                    	case 1 :
                    	    // InternalMeasurementDSL.g:2141:6: (lv_stages_7_0= ruleStage )
                    	    {
                    	    // InternalMeasurementDSL.g:2141:6: (lv_stages_7_0= ruleStage )
                    	    // InternalMeasurementDSL.g:2142:7: lv_stages_7_0= ruleStage
                    	    {

                    	    							newCompositeNode(grammarAccess.getWhatAccess().getStagesStageParserRuleCall_2_1_2_0());
                    	    						
                    	    pushFollow(FOLLOW_49);
                    	    lv_stages_7_0=ruleStage();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getWhatRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"stages",
                    	    								lv_stages_7_0,
                    	    								"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Stage");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    if ( cnt29 >= 1 ) break loop29;
                                EarlyExitException eee =
                                    new EarlyExitException(29, input);
                                throw eee;
                        }
                        cnt29++;
                    } while (true);


                    }


                    }
                    break;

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
    // $ANTLR end "ruleWhat"


    // $ANTLR start "entryRuleStage"
    // InternalMeasurementDSL.g:2165:1: entryRuleStage returns [EObject current=null] : iv_ruleStage= ruleStage EOF ;
    public final EObject entryRuleStage() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStage = null;


        try {
            // InternalMeasurementDSL.g:2165:46: (iv_ruleStage= ruleStage EOF )
            // InternalMeasurementDSL.g:2166:2: iv_ruleStage= ruleStage EOF
            {
             newCompositeNode(grammarAccess.getStageRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStage=ruleStage();

            state._fsp--;

             current =iv_ruleStage; 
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
    // $ANTLR end "entryRuleStage"


    // $ANTLR start "ruleStage"
    // InternalMeasurementDSL.g:2172:1: ruleStage returns [EObject current=null] : (otherlv_0= 'stage' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'jobs' otherlv_4= ':' ( (lv_jobs_5_0= ruleJob ) )+ )? ) ;
    public final EObject ruleStage() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        EObject lv_jobs_5_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:2178:2: ( (otherlv_0= 'stage' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'jobs' otherlv_4= ':' ( (lv_jobs_5_0= ruleJob ) )+ )? ) )
            // InternalMeasurementDSL.g:2179:2: (otherlv_0= 'stage' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'jobs' otherlv_4= ':' ( (lv_jobs_5_0= ruleJob ) )+ )? )
            {
            // InternalMeasurementDSL.g:2179:2: (otherlv_0= 'stage' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'jobs' otherlv_4= ':' ( (lv_jobs_5_0= ruleJob ) )+ )? )
            // InternalMeasurementDSL.g:2180:3: otherlv_0= 'stage' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'jobs' otherlv_4= ':' ( (lv_jobs_5_0= ruleJob ) )+ )?
            {
            otherlv_0=(Token)match(input,49,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getStageAccess().getStageKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_50); 

            			newLeafNode(otherlv_1, grammarAccess.getStageAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:2188:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalMeasurementDSL.g:2189:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalMeasurementDSL.g:2189:4: (lv_name_2_0= RULE_STRING )
            // InternalMeasurementDSL.g:2190:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_51); 

            					newLeafNode(lv_name_2_0, grammarAccess.getStageAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStageRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalMeasurementDSL.g:2206:3: (otherlv_3= 'jobs' otherlv_4= ':' ( (lv_jobs_5_0= ruleJob ) )+ )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==47) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // InternalMeasurementDSL.g:2207:4: otherlv_3= 'jobs' otherlv_4= ':' ( (lv_jobs_5_0= ruleJob ) )+
                    {
                    otherlv_3=(Token)match(input,47,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getStageAccess().getJobsKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_46); 

                    				newLeafNode(otherlv_4, grammarAccess.getStageAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:2215:4: ( (lv_jobs_5_0= ruleJob ) )+
                    int cnt31=0;
                    loop31:
                    do {
                        int alt31=2;
                        int LA31_0 = input.LA(1);

                        if ( (LA31_0==50) ) {
                            alt31=1;
                        }


                        switch (alt31) {
                    	case 1 :
                    	    // InternalMeasurementDSL.g:2216:5: (lv_jobs_5_0= ruleJob )
                    	    {
                    	    // InternalMeasurementDSL.g:2216:5: (lv_jobs_5_0= ruleJob )
                    	    // InternalMeasurementDSL.g:2217:6: lv_jobs_5_0= ruleJob
                    	    {

                    	    						newCompositeNode(grammarAccess.getStageAccess().getJobsJobParserRuleCall_3_2_0());
                    	    					
                    	    pushFollow(FOLLOW_47);
                    	    lv_jobs_5_0=ruleJob();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getStageRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"jobs",
                    	    							lv_jobs_5_0,
                    	    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Job");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    if ( cnt31 >= 1 ) break loop31;
                                EarlyExitException eee =
                                    new EarlyExitException(31, input);
                                throw eee;
                        }
                        cnt31++;
                    } while (true);


                    }
                    break;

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
    // $ANTLR end "ruleStage"


    // $ANTLR start "entryRuleJob"
    // InternalMeasurementDSL.g:2239:1: entryRuleJob returns [EObject current=null] : iv_ruleJob= ruleJob EOF ;
    public final EObject entryRuleJob() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleJob = null;


        try {
            // InternalMeasurementDSL.g:2239:44: (iv_ruleJob= ruleJob EOF )
            // InternalMeasurementDSL.g:2240:2: iv_ruleJob= ruleJob EOF
            {
             newCompositeNode(grammarAccess.getJobRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleJob=ruleJob();

            state._fsp--;

             current =iv_ruleJob; 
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
    // $ANTLR end "entryRuleJob"


    // $ANTLR start "ruleJob"
    // InternalMeasurementDSL.g:2246:1: ruleJob returns [EObject current=null] : (otherlv_0= 'job' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'steps' otherlv_4= ':' ( (lv_steps_5_0= ruleStep ) ) (otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) ) )* )? ) ;
    public final EObject ruleJob() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        EObject lv_steps_5_0 = null;

        EObject lv_steps_7_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:2252:2: ( (otherlv_0= 'job' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'steps' otherlv_4= ':' ( (lv_steps_5_0= ruleStep ) ) (otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) ) )* )? ) )
            // InternalMeasurementDSL.g:2253:2: (otherlv_0= 'job' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'steps' otherlv_4= ':' ( (lv_steps_5_0= ruleStep ) ) (otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) ) )* )? )
            {
            // InternalMeasurementDSL.g:2253:2: (otherlv_0= 'job' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'steps' otherlv_4= ':' ( (lv_steps_5_0= ruleStep ) ) (otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) ) )* )? )
            // InternalMeasurementDSL.g:2254:3: otherlv_0= 'job' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) (otherlv_3= 'steps' otherlv_4= ':' ( (lv_steps_5_0= ruleStep ) ) (otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) ) )* )?
            {
            otherlv_0=(Token)match(input,50,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getJobAccess().getJobKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_50); 

            			newLeafNode(otherlv_1, grammarAccess.getJobAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:2262:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalMeasurementDSL.g:2263:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalMeasurementDSL.g:2263:4: (lv_name_2_0= RULE_STRING )
            // InternalMeasurementDSL.g:2264:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_52); 

            					newLeafNode(lv_name_2_0, grammarAccess.getJobAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getJobRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalMeasurementDSL.g:2280:3: (otherlv_3= 'steps' otherlv_4= ':' ( (lv_steps_5_0= ruleStep ) ) (otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) ) )* )?
            int alt34=2;
            int LA34_0 = input.LA(1);

            if ( (LA34_0==51) ) {
                alt34=1;
            }
            switch (alt34) {
                case 1 :
                    // InternalMeasurementDSL.g:2281:4: otherlv_3= 'steps' otherlv_4= ':' ( (lv_steps_5_0= ruleStep ) ) (otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) ) )*
                    {
                    otherlv_3=(Token)match(input,51,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getJobAccess().getStepsKeyword_3_0());
                    			
                    otherlv_4=(Token)match(input,12,FOLLOW_34); 

                    				newLeafNode(otherlv_4, grammarAccess.getJobAccess().getColonKeyword_3_1());
                    			
                    // InternalMeasurementDSL.g:2289:4: ( (lv_steps_5_0= ruleStep ) )
                    // InternalMeasurementDSL.g:2290:5: (lv_steps_5_0= ruleStep )
                    {
                    // InternalMeasurementDSL.g:2290:5: (lv_steps_5_0= ruleStep )
                    // InternalMeasurementDSL.g:2291:6: lv_steps_5_0= ruleStep
                    {

                    						newCompositeNode(grammarAccess.getJobAccess().getStepsStepParserRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_31);
                    lv_steps_5_0=ruleStep();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getJobRule());
                    						}
                    						add(
                    							current,
                    							"steps",
                    							lv_steps_5_0,
                    							"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Step");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalMeasurementDSL.g:2308:4: (otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) ) )*
                    loop33:
                    do {
                        int alt33=2;
                        int LA33_0 = input.LA(1);

                        if ( (LA33_0==34) ) {
                            alt33=1;
                        }


                        switch (alt33) {
                    	case 1 :
                    	    // InternalMeasurementDSL.g:2309:5: otherlv_6= ',' ( (lv_steps_7_0= ruleStep ) )
                    	    {
                    	    otherlv_6=(Token)match(input,34,FOLLOW_34); 

                    	    					newLeafNode(otherlv_6, grammarAccess.getJobAccess().getCommaKeyword_3_3_0());
                    	    				
                    	    // InternalMeasurementDSL.g:2313:5: ( (lv_steps_7_0= ruleStep ) )
                    	    // InternalMeasurementDSL.g:2314:6: (lv_steps_7_0= ruleStep )
                    	    {
                    	    // InternalMeasurementDSL.g:2314:6: (lv_steps_7_0= ruleStep )
                    	    // InternalMeasurementDSL.g:2315:7: lv_steps_7_0= ruleStep
                    	    {

                    	    							newCompositeNode(grammarAccess.getJobAccess().getStepsStepParserRuleCall_3_3_1_0());
                    	    						
                    	    pushFollow(FOLLOW_31);
                    	    lv_steps_7_0=ruleStep();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getJobRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"steps",
                    	    								lv_steps_7_0,
                    	    								"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.Step");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop33;
                        }
                    } while (true);


                    }
                    break;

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
    // $ANTLR end "ruleJob"


    // $ANTLR start "entryRuleStep"
    // InternalMeasurementDSL.g:2338:1: entryRuleStep returns [EObject current=null] : iv_ruleStep= ruleStep EOF ;
    public final EObject entryRuleStep() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStep = null;


        try {
            // InternalMeasurementDSL.g:2338:45: (iv_ruleStep= ruleStep EOF )
            // InternalMeasurementDSL.g:2339:2: iv_ruleStep= ruleStep EOF
            {
             newCompositeNode(grammarAccess.getStepRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStep=ruleStep();

            state._fsp--;

             current =iv_ruleStep; 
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
    // $ANTLR end "entryRuleStep"


    // $ANTLR start "ruleStep"
    // InternalMeasurementDSL.g:2345:1: ruleStep returns [EObject current=null] : ( (lv_index_0_0= RULE_INT ) ) ;
    public final EObject ruleStep() throws RecognitionException {
        EObject current = null;

        Token lv_index_0_0=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2351:2: ( ( (lv_index_0_0= RULE_INT ) ) )
            // InternalMeasurementDSL.g:2352:2: ( (lv_index_0_0= RULE_INT ) )
            {
            // InternalMeasurementDSL.g:2352:2: ( (lv_index_0_0= RULE_INT ) )
            // InternalMeasurementDSL.g:2353:3: (lv_index_0_0= RULE_INT )
            {
            // InternalMeasurementDSL.g:2353:3: (lv_index_0_0= RULE_INT )
            // InternalMeasurementDSL.g:2354:4: lv_index_0_0= RULE_INT
            {
            lv_index_0_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            				newLeafNode(lv_index_0_0, grammarAccess.getStepAccess().getIndexINTTerminalRuleCall_0());
            			

            				if (current==null) {
            					current = createModelElement(grammarAccess.getStepRule());
            				}
            				setWithLastConsumed(
            					current,
            					"index",
            					lv_index_0_0,
            					"org.eclipse.xtext.common.Terminals.INT");
            			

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
    // $ANTLR end "ruleStep"


    // $ANTLR start "entryRuleRefactoring"
    // InternalMeasurementDSL.g:2373:1: entryRuleRefactoring returns [EObject current=null] : iv_ruleRefactoring= ruleRefactoring EOF ;
    public final EObject entryRuleRefactoring() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRefactoring = null;


        try {
            // InternalMeasurementDSL.g:2373:52: (iv_ruleRefactoring= ruleRefactoring EOF )
            // InternalMeasurementDSL.g:2374:2: iv_ruleRefactoring= ruleRefactoring EOF
            {
             newCompositeNode(grammarAccess.getRefactoringRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRefactoring=ruleRefactoring();

            state._fsp--;

             current =iv_ruleRefactoring; 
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
    // $ANTLR end "entryRuleRefactoring"


    // $ANTLR start "ruleRefactoring"
    // InternalMeasurementDSL.g:2380:1: ruleRefactoring returns [EObject current=null] : (otherlv_0= 'refactoring' otherlv_1= ':' ( (lv_tool_2_0= ruleRefactoringTool ) ) ( (lv_target_3_0= ruleRefactoringTarget ) ) otherlv_4= 'rules' otherlv_5= ':' ( (lv_rules_6_0= ruleRefactoringRule ) )+ ) ;
    public final EObject ruleRefactoring() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        EObject lv_tool_2_0 = null;

        EObject lv_target_3_0 = null;

        EObject lv_rules_6_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:2386:2: ( (otherlv_0= 'refactoring' otherlv_1= ':' ( (lv_tool_2_0= ruleRefactoringTool ) ) ( (lv_target_3_0= ruleRefactoringTarget ) ) otherlv_4= 'rules' otherlv_5= ':' ( (lv_rules_6_0= ruleRefactoringRule ) )+ ) )
            // InternalMeasurementDSL.g:2387:2: (otherlv_0= 'refactoring' otherlv_1= ':' ( (lv_tool_2_0= ruleRefactoringTool ) ) ( (lv_target_3_0= ruleRefactoringTarget ) ) otherlv_4= 'rules' otherlv_5= ':' ( (lv_rules_6_0= ruleRefactoringRule ) )+ )
            {
            // InternalMeasurementDSL.g:2387:2: (otherlv_0= 'refactoring' otherlv_1= ':' ( (lv_tool_2_0= ruleRefactoringTool ) ) ( (lv_target_3_0= ruleRefactoringTarget ) ) otherlv_4= 'rules' otherlv_5= ':' ( (lv_rules_6_0= ruleRefactoringRule ) )+ )
            // InternalMeasurementDSL.g:2388:3: otherlv_0= 'refactoring' otherlv_1= ':' ( (lv_tool_2_0= ruleRefactoringTool ) ) ( (lv_target_3_0= ruleRefactoringTarget ) ) otherlv_4= 'rules' otherlv_5= ':' ( (lv_rules_6_0= ruleRefactoringRule ) )+
            {
            otherlv_0=(Token)match(input,52,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getRefactoringAccess().getRefactoringKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_13); 

            			newLeafNode(otherlv_1, grammarAccess.getRefactoringAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:2396:3: ( (lv_tool_2_0= ruleRefactoringTool ) )
            // InternalMeasurementDSL.g:2397:4: (lv_tool_2_0= ruleRefactoringTool )
            {
            // InternalMeasurementDSL.g:2397:4: (lv_tool_2_0= ruleRefactoringTool )
            // InternalMeasurementDSL.g:2398:5: lv_tool_2_0= ruleRefactoringTool
            {

            					newCompositeNode(grammarAccess.getRefactoringAccess().getToolRefactoringToolParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_53);
            lv_tool_2_0=ruleRefactoringTool();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRefactoringRule());
            					}
            					set(
            						current,
            						"tool",
            						lv_tool_2_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.RefactoringTool");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMeasurementDSL.g:2415:3: ( (lv_target_3_0= ruleRefactoringTarget ) )
            // InternalMeasurementDSL.g:2416:4: (lv_target_3_0= ruleRefactoringTarget )
            {
            // InternalMeasurementDSL.g:2416:4: (lv_target_3_0= ruleRefactoringTarget )
            // InternalMeasurementDSL.g:2417:5: lv_target_3_0= ruleRefactoringTarget
            {

            					newCompositeNode(grammarAccess.getRefactoringAccess().getTargetRefactoringTargetParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_54);
            lv_target_3_0=ruleRefactoringTarget();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRefactoringRule());
            					}
            					set(
            						current,
            						"target",
            						lv_target_3_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.RefactoringTarget");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,53,FOLLOW_3); 

            			newLeafNode(otherlv_4, grammarAccess.getRefactoringAccess().getRulesKeyword_4());
            		
            otherlv_5=(Token)match(input,12,FOLLOW_55); 

            			newLeafNode(otherlv_5, grammarAccess.getRefactoringAccess().getColonKeyword_5());
            		
            // InternalMeasurementDSL.g:2442:3: ( (lv_rules_6_0= ruleRefactoringRule ) )+
            int cnt35=0;
            loop35:
            do {
                int alt35=2;
                int LA35_0 = input.LA(1);

                if ( (LA35_0==58) ) {
                    alt35=1;
                }


                switch (alt35) {
            	case 1 :
            	    // InternalMeasurementDSL.g:2443:4: (lv_rules_6_0= ruleRefactoringRule )
            	    {
            	    // InternalMeasurementDSL.g:2443:4: (lv_rules_6_0= ruleRefactoringRule )
            	    // InternalMeasurementDSL.g:2444:5: lv_rules_6_0= ruleRefactoringRule
            	    {

            	    					newCompositeNode(grammarAccess.getRefactoringAccess().getRulesRefactoringRuleParserRuleCall_6_0());
            	    				
            	    pushFollow(FOLLOW_56);
            	    lv_rules_6_0=ruleRefactoringRule();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getRefactoringRule());
            	    					}
            	    					add(
            	    						current,
            	    						"rules",
            	    						lv_rules_6_0,
            	    						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.RefactoringRule");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt35 >= 1 ) break loop35;
                        EarlyExitException eee =
                            new EarlyExitException(35, input);
                        throw eee;
                }
                cnt35++;
            } while (true);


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
    // $ANTLR end "ruleRefactoring"


    // $ANTLR start "entryRuleRefactoringTool"
    // InternalMeasurementDSL.g:2465:1: entryRuleRefactoringTool returns [EObject current=null] : iv_ruleRefactoringTool= ruleRefactoringTool EOF ;
    public final EObject entryRuleRefactoringTool() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRefactoringTool = null;


        try {
            // InternalMeasurementDSL.g:2465:56: (iv_ruleRefactoringTool= ruleRefactoringTool EOF )
            // InternalMeasurementDSL.g:2466:2: iv_ruleRefactoringTool= ruleRefactoringTool EOF
            {
             newCompositeNode(grammarAccess.getRefactoringToolRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRefactoringTool=ruleRefactoringTool();

            state._fsp--;

             current =iv_ruleRefactoringTool; 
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
    // $ANTLR end "entryRuleRefactoringTool"


    // $ANTLR start "ruleRefactoringTool"
    // InternalMeasurementDSL.g:2472:1: ruleRefactoringTool returns [EObject current=null] : (otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) ) ;
    public final EObject ruleRefactoringTool() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2478:2: ( (otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) ) )
            // InternalMeasurementDSL.g:2479:2: (otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) )
            {
            // InternalMeasurementDSL.g:2479:2: (otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) )
            // InternalMeasurementDSL.g:2480:3: otherlv_0= 'tool' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,25,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getRefactoringToolAccess().getToolKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_50); 

            			newLeafNode(otherlv_1, grammarAccess.getRefactoringToolAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:2488:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalMeasurementDSL.g:2489:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalMeasurementDSL.g:2489:4: (lv_name_2_0= RULE_STRING )
            // InternalMeasurementDSL.g:2490:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_name_2_0, grammarAccess.getRefactoringToolAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRefactoringToolRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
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
    // $ANTLR end "ruleRefactoringTool"


    // $ANTLR start "entryRuleRefactoringTarget"
    // InternalMeasurementDSL.g:2510:1: entryRuleRefactoringTarget returns [EObject current=null] : iv_ruleRefactoringTarget= ruleRefactoringTarget EOF ;
    public final EObject entryRuleRefactoringTarget() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRefactoringTarget = null;


        try {
            // InternalMeasurementDSL.g:2510:58: (iv_ruleRefactoringTarget= ruleRefactoringTarget EOF )
            // InternalMeasurementDSL.g:2511:2: iv_ruleRefactoringTarget= ruleRefactoringTarget EOF
            {
             newCompositeNode(grammarAccess.getRefactoringTargetRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRefactoringTarget=ruleRefactoringTarget();

            state._fsp--;

             current =iv_ruleRefactoringTarget; 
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
    // $ANTLR end "entryRuleRefactoringTarget"


    // $ANTLR start "ruleRefactoringTarget"
    // InternalMeasurementDSL.g:2517:1: ruleRefactoringTarget returns [EObject current=null] : (otherlv_0= 'target' otherlv_1= ':' otherlv_2= 'path' otherlv_3= ':' ( (lv_path_4_0= RULE_STRING ) ) (otherlv_5= 'excludePaths' otherlv_6= ':' ( (lv_excludePaths_7_0= RULE_STRING ) ) (otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) ) )* )? otherlv_10= 'recursive' otherlv_11= ':' ( (lv_recursive_12_0= ruleBOOLEAN ) ) ) ;
    public final EObject ruleRefactoringTarget() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_path_4_0=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token lv_excludePaths_7_0=null;
        Token otherlv_8=null;
        Token lv_excludePaths_9_0=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        AntlrDatatypeRuleToken lv_recursive_12_0 = null;



        	enterRule();

        try {
            // InternalMeasurementDSL.g:2523:2: ( (otherlv_0= 'target' otherlv_1= ':' otherlv_2= 'path' otherlv_3= ':' ( (lv_path_4_0= RULE_STRING ) ) (otherlv_5= 'excludePaths' otherlv_6= ':' ( (lv_excludePaths_7_0= RULE_STRING ) ) (otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) ) )* )? otherlv_10= 'recursive' otherlv_11= ':' ( (lv_recursive_12_0= ruleBOOLEAN ) ) ) )
            // InternalMeasurementDSL.g:2524:2: (otherlv_0= 'target' otherlv_1= ':' otherlv_2= 'path' otherlv_3= ':' ( (lv_path_4_0= RULE_STRING ) ) (otherlv_5= 'excludePaths' otherlv_6= ':' ( (lv_excludePaths_7_0= RULE_STRING ) ) (otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) ) )* )? otherlv_10= 'recursive' otherlv_11= ':' ( (lv_recursive_12_0= ruleBOOLEAN ) ) )
            {
            // InternalMeasurementDSL.g:2524:2: (otherlv_0= 'target' otherlv_1= ':' otherlv_2= 'path' otherlv_3= ':' ( (lv_path_4_0= RULE_STRING ) ) (otherlv_5= 'excludePaths' otherlv_6= ':' ( (lv_excludePaths_7_0= RULE_STRING ) ) (otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) ) )* )? otherlv_10= 'recursive' otherlv_11= ':' ( (lv_recursive_12_0= ruleBOOLEAN ) ) )
            // InternalMeasurementDSL.g:2525:3: otherlv_0= 'target' otherlv_1= ':' otherlv_2= 'path' otherlv_3= ':' ( (lv_path_4_0= RULE_STRING ) ) (otherlv_5= 'excludePaths' otherlv_6= ':' ( (lv_excludePaths_7_0= RULE_STRING ) ) (otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) ) )* )? otherlv_10= 'recursive' otherlv_11= ':' ( (lv_recursive_12_0= ruleBOOLEAN ) )
            {
            otherlv_0=(Token)match(input,54,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getRefactoringTargetAccess().getTargetKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_57); 

            			newLeafNode(otherlv_1, grammarAccess.getRefactoringTargetAccess().getColonKeyword_1());
            		
            otherlv_2=(Token)match(input,55,FOLLOW_3); 

            			newLeafNode(otherlv_2, grammarAccess.getRefactoringTargetAccess().getPathKeyword_2());
            		
            otherlv_3=(Token)match(input,12,FOLLOW_50); 

            			newLeafNode(otherlv_3, grammarAccess.getRefactoringTargetAccess().getColonKeyword_3());
            		
            // InternalMeasurementDSL.g:2541:3: ( (lv_path_4_0= RULE_STRING ) )
            // InternalMeasurementDSL.g:2542:4: (lv_path_4_0= RULE_STRING )
            {
            // InternalMeasurementDSL.g:2542:4: (lv_path_4_0= RULE_STRING )
            // InternalMeasurementDSL.g:2543:5: lv_path_4_0= RULE_STRING
            {
            lv_path_4_0=(Token)match(input,RULE_STRING,FOLLOW_58); 

            					newLeafNode(lv_path_4_0, grammarAccess.getRefactoringTargetAccess().getPathSTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRefactoringTargetRule());
            					}
            					setWithLastConsumed(
            						current,
            						"path",
            						lv_path_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalMeasurementDSL.g:2559:3: (otherlv_5= 'excludePaths' otherlv_6= ':' ( (lv_excludePaths_7_0= RULE_STRING ) ) (otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) ) )* )?
            int alt37=2;
            int LA37_0 = input.LA(1);

            if ( (LA37_0==56) ) {
                alt37=1;
            }
            switch (alt37) {
                case 1 :
                    // InternalMeasurementDSL.g:2560:4: otherlv_5= 'excludePaths' otherlv_6= ':' ( (lv_excludePaths_7_0= RULE_STRING ) ) (otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) ) )*
                    {
                    otherlv_5=(Token)match(input,56,FOLLOW_3); 

                    				newLeafNode(otherlv_5, grammarAccess.getRefactoringTargetAccess().getExcludePathsKeyword_5_0());
                    			
                    otherlv_6=(Token)match(input,12,FOLLOW_50); 

                    				newLeafNode(otherlv_6, grammarAccess.getRefactoringTargetAccess().getColonKeyword_5_1());
                    			
                    // InternalMeasurementDSL.g:2568:4: ( (lv_excludePaths_7_0= RULE_STRING ) )
                    // InternalMeasurementDSL.g:2569:5: (lv_excludePaths_7_0= RULE_STRING )
                    {
                    // InternalMeasurementDSL.g:2569:5: (lv_excludePaths_7_0= RULE_STRING )
                    // InternalMeasurementDSL.g:2570:6: lv_excludePaths_7_0= RULE_STRING
                    {
                    lv_excludePaths_7_0=(Token)match(input,RULE_STRING,FOLLOW_59); 

                    						newLeafNode(lv_excludePaths_7_0, grammarAccess.getRefactoringTargetAccess().getExcludePathsSTRINGTerminalRuleCall_5_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getRefactoringTargetRule());
                    						}
                    						addWithLastConsumed(
                    							current,
                    							"excludePaths",
                    							lv_excludePaths_7_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }

                    // InternalMeasurementDSL.g:2586:4: (otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) ) )*
                    loop36:
                    do {
                        int alt36=2;
                        int LA36_0 = input.LA(1);

                        if ( (LA36_0==34) ) {
                            alt36=1;
                        }


                        switch (alt36) {
                    	case 1 :
                    	    // InternalMeasurementDSL.g:2587:5: otherlv_8= ',' ( (lv_excludePaths_9_0= RULE_STRING ) )
                    	    {
                    	    otherlv_8=(Token)match(input,34,FOLLOW_50); 

                    	    					newLeafNode(otherlv_8, grammarAccess.getRefactoringTargetAccess().getCommaKeyword_5_3_0());
                    	    				
                    	    // InternalMeasurementDSL.g:2591:5: ( (lv_excludePaths_9_0= RULE_STRING ) )
                    	    // InternalMeasurementDSL.g:2592:6: (lv_excludePaths_9_0= RULE_STRING )
                    	    {
                    	    // InternalMeasurementDSL.g:2592:6: (lv_excludePaths_9_0= RULE_STRING )
                    	    // InternalMeasurementDSL.g:2593:7: lv_excludePaths_9_0= RULE_STRING
                    	    {
                    	    lv_excludePaths_9_0=(Token)match(input,RULE_STRING,FOLLOW_59); 

                    	    							newLeafNode(lv_excludePaths_9_0, grammarAccess.getRefactoringTargetAccess().getExcludePathsSTRINGTerminalRuleCall_5_3_1_0());
                    	    						

                    	    							if (current==null) {
                    	    								current = createModelElement(grammarAccess.getRefactoringTargetRule());
                    	    							}
                    	    							addWithLastConsumed(
                    	    								current,
                    	    								"excludePaths",
                    	    								lv_excludePaths_9_0,
                    	    								"org.eclipse.xtext.common.Terminals.STRING");
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop36;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_10=(Token)match(input,57,FOLLOW_3); 

            			newLeafNode(otherlv_10, grammarAccess.getRefactoringTargetAccess().getRecursiveKeyword_6());
            		
            otherlv_11=(Token)match(input,12,FOLLOW_30); 

            			newLeafNode(otherlv_11, grammarAccess.getRefactoringTargetAccess().getColonKeyword_7());
            		
            // InternalMeasurementDSL.g:2619:3: ( (lv_recursive_12_0= ruleBOOLEAN ) )
            // InternalMeasurementDSL.g:2620:4: (lv_recursive_12_0= ruleBOOLEAN )
            {
            // InternalMeasurementDSL.g:2620:4: (lv_recursive_12_0= ruleBOOLEAN )
            // InternalMeasurementDSL.g:2621:5: lv_recursive_12_0= ruleBOOLEAN
            {

            					newCompositeNode(grammarAccess.getRefactoringTargetAccess().getRecursiveBOOLEANParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_2);
            lv_recursive_12_0=ruleBOOLEAN();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRefactoringTargetRule());
            					}
            					set(
            						current,
            						"recursive",
            						lv_recursive_12_0,
            						"uclm.esi.alarcos.greenteam.measurement.MeasurementDSL.BOOLEAN");
            					afterParserOrEnumRuleCall();
            				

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
    // $ANTLR end "ruleRefactoringTarget"


    // $ANTLR start "entryRuleRefactoringRule"
    // InternalMeasurementDSL.g:2642:1: entryRuleRefactoringRule returns [EObject current=null] : iv_ruleRefactoringRule= ruleRefactoringRule EOF ;
    public final EObject entryRuleRefactoringRule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRefactoringRule = null;


        try {
            // InternalMeasurementDSL.g:2642:56: (iv_ruleRefactoringRule= ruleRefactoringRule EOF )
            // InternalMeasurementDSL.g:2643:2: iv_ruleRefactoringRule= ruleRefactoringRule EOF
            {
             newCompositeNode(grammarAccess.getRefactoringRuleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRefactoringRule=ruleRefactoringRule();

            state._fsp--;

             current =iv_ruleRefactoringRule; 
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
    // $ANTLR end "entryRuleRefactoringRule"


    // $ANTLR start "ruleRefactoringRule"
    // InternalMeasurementDSL.g:2649:1: ruleRefactoringRule returns [EObject current=null] : (otherlv_0= 'rule' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) ) ;
    public final EObject ruleRefactoringRule() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2655:2: ( (otherlv_0= 'rule' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) ) )
            // InternalMeasurementDSL.g:2656:2: (otherlv_0= 'rule' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) )
            {
            // InternalMeasurementDSL.g:2656:2: (otherlv_0= 'rule' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) ) )
            // InternalMeasurementDSL.g:2657:3: otherlv_0= 'rule' otherlv_1= ':' ( (lv_name_2_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,58,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getRefactoringRuleAccess().getRuleKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_50); 

            			newLeafNode(otherlv_1, grammarAccess.getRefactoringRuleAccess().getColonKeyword_1());
            		
            // InternalMeasurementDSL.g:2665:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalMeasurementDSL.g:2666:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalMeasurementDSL.g:2666:4: (lv_name_2_0= RULE_STRING )
            // InternalMeasurementDSL.g:2667:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_name_2_0, grammarAccess.getRefactoringRuleAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRefactoringRuleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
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
    // $ANTLR end "ruleRefactoringRule"


    // $ANTLR start "entryRuleBOOLEAN"
    // InternalMeasurementDSL.g:2687:1: entryRuleBOOLEAN returns [String current=null] : iv_ruleBOOLEAN= ruleBOOLEAN EOF ;
    public final String entryRuleBOOLEAN() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleBOOLEAN = null;


        try {
            // InternalMeasurementDSL.g:2687:47: (iv_ruleBOOLEAN= ruleBOOLEAN EOF )
            // InternalMeasurementDSL.g:2688:2: iv_ruleBOOLEAN= ruleBOOLEAN EOF
            {
             newCompositeNode(grammarAccess.getBOOLEANRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBOOLEAN=ruleBOOLEAN();

            state._fsp--;

             current =iv_ruleBOOLEAN.getText(); 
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
    // $ANTLR end "entryRuleBOOLEAN"


    // $ANTLR start "ruleBOOLEAN"
    // InternalMeasurementDSL.g:2694:1: ruleBOOLEAN returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'true' | kw= 'false' ) ;
    public final AntlrDatatypeRuleToken ruleBOOLEAN() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2700:2: ( (kw= 'true' | kw= 'false' ) )
            // InternalMeasurementDSL.g:2701:2: (kw= 'true' | kw= 'false' )
            {
            // InternalMeasurementDSL.g:2701:2: (kw= 'true' | kw= 'false' )
            int alt38=2;
            int LA38_0 = input.LA(1);

            if ( (LA38_0==59) ) {
                alt38=1;
            }
            else if ( (LA38_0==60) ) {
                alt38=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 38, 0, input);

                throw nvae;
            }
            switch (alt38) {
                case 1 :
                    // InternalMeasurementDSL.g:2702:3: kw= 'true'
                    {
                    kw=(Token)match(input,59,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBOOLEANAccess().getTrueKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2708:3: kw= 'false'
                    {
                    kw=(Token)match(input,60,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBOOLEANAccess().getFalseKeyword_1());
                    		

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
    // $ANTLR end "ruleBOOLEAN"


    // $ANTLR start "rulePerfEvent"
    // InternalMeasurementDSL.g:2717:1: rulePerfEvent returns [Enumerator current=null] : ( (enumLiteral_0= 'power/energy-cores/' ) | (enumLiteral_1= 'power/energy-gpu/' ) | (enumLiteral_2= 'power/energy-pkg/' ) | (enumLiteral_3= 'power/energy-psys/' ) | (enumLiteral_4= 'power/energy-ram/' ) ) ;
    public final Enumerator rulePerfEvent() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2723:2: ( ( (enumLiteral_0= 'power/energy-cores/' ) | (enumLiteral_1= 'power/energy-gpu/' ) | (enumLiteral_2= 'power/energy-pkg/' ) | (enumLiteral_3= 'power/energy-psys/' ) | (enumLiteral_4= 'power/energy-ram/' ) ) )
            // InternalMeasurementDSL.g:2724:2: ( (enumLiteral_0= 'power/energy-cores/' ) | (enumLiteral_1= 'power/energy-gpu/' ) | (enumLiteral_2= 'power/energy-pkg/' ) | (enumLiteral_3= 'power/energy-psys/' ) | (enumLiteral_4= 'power/energy-ram/' ) )
            {
            // InternalMeasurementDSL.g:2724:2: ( (enumLiteral_0= 'power/energy-cores/' ) | (enumLiteral_1= 'power/energy-gpu/' ) | (enumLiteral_2= 'power/energy-pkg/' ) | (enumLiteral_3= 'power/energy-psys/' ) | (enumLiteral_4= 'power/energy-ram/' ) )
            int alt39=5;
            switch ( input.LA(1) ) {
            case 61:
                {
                alt39=1;
                }
                break;
            case 62:
                {
                alt39=2;
                }
                break;
            case 63:
                {
                alt39=3;
                }
                break;
            case 64:
                {
                alt39=4;
                }
                break;
            case 65:
                {
                alt39=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 39, 0, input);

                throw nvae;
            }

            switch (alt39) {
                case 1 :
                    // InternalMeasurementDSL.g:2725:3: (enumLiteral_0= 'power/energy-cores/' )
                    {
                    // InternalMeasurementDSL.g:2725:3: (enumLiteral_0= 'power/energy-cores/' )
                    // InternalMeasurementDSL.g:2726:4: enumLiteral_0= 'power/energy-cores/'
                    {
                    enumLiteral_0=(Token)match(input,61,FOLLOW_2); 

                    				current = grammarAccess.getPerfEventAccess().getPOWER_ENERGY_CORESEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getPerfEventAccess().getPOWER_ENERGY_CORESEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2733:3: (enumLiteral_1= 'power/energy-gpu/' )
                    {
                    // InternalMeasurementDSL.g:2733:3: (enumLiteral_1= 'power/energy-gpu/' )
                    // InternalMeasurementDSL.g:2734:4: enumLiteral_1= 'power/energy-gpu/'
                    {
                    enumLiteral_1=(Token)match(input,62,FOLLOW_2); 

                    				current = grammarAccess.getPerfEventAccess().getPOWER_ENERGY_GPUEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getPerfEventAccess().getPOWER_ENERGY_GPUEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMeasurementDSL.g:2741:3: (enumLiteral_2= 'power/energy-pkg/' )
                    {
                    // InternalMeasurementDSL.g:2741:3: (enumLiteral_2= 'power/energy-pkg/' )
                    // InternalMeasurementDSL.g:2742:4: enumLiteral_2= 'power/energy-pkg/'
                    {
                    enumLiteral_2=(Token)match(input,63,FOLLOW_2); 

                    				current = grammarAccess.getPerfEventAccess().getPOWER_ENERGY_PKGEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getPerfEventAccess().getPOWER_ENERGY_PKGEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalMeasurementDSL.g:2749:3: (enumLiteral_3= 'power/energy-psys/' )
                    {
                    // InternalMeasurementDSL.g:2749:3: (enumLiteral_3= 'power/energy-psys/' )
                    // InternalMeasurementDSL.g:2750:4: enumLiteral_3= 'power/energy-psys/'
                    {
                    enumLiteral_3=(Token)match(input,64,FOLLOW_2); 

                    				current = grammarAccess.getPerfEventAccess().getPOWER_ENERGY_PSYSEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getPerfEventAccess().getPOWER_ENERGY_PSYSEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalMeasurementDSL.g:2757:3: (enumLiteral_4= 'power/energy-ram/' )
                    {
                    // InternalMeasurementDSL.g:2757:3: (enumLiteral_4= 'power/energy-ram/' )
                    // InternalMeasurementDSL.g:2758:4: enumLiteral_4= 'power/energy-ram/'
                    {
                    enumLiteral_4=(Token)match(input,65,FOLLOW_2); 

                    				current = grammarAccess.getPerfEventAccess().getPOWER_ENERGY_RAMEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getPerfEventAccess().getPOWER_ENERGY_RAMEnumLiteralDeclaration_4());
                    			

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
    // $ANTLR end "rulePerfEvent"


    // $ANTLR start "ruleEETComponent"
    // InternalMeasurementDSL.g:2768:1: ruleEETComponent returns [Enumerator current=null] : ( (enumLiteral_0= 'hdd' ) | (enumLiteral_1= 'graphicsCard' ) | (enumLiteral_2= 'process' ) | (enumLiteral_3= 'monitor' ) | (enumLiteral_4= 'dut' ) ) ;
    public final Enumerator ruleEETComponent() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2774:2: ( ( (enumLiteral_0= 'hdd' ) | (enumLiteral_1= 'graphicsCard' ) | (enumLiteral_2= 'process' ) | (enumLiteral_3= 'monitor' ) | (enumLiteral_4= 'dut' ) ) )
            // InternalMeasurementDSL.g:2775:2: ( (enumLiteral_0= 'hdd' ) | (enumLiteral_1= 'graphicsCard' ) | (enumLiteral_2= 'process' ) | (enumLiteral_3= 'monitor' ) | (enumLiteral_4= 'dut' ) )
            {
            // InternalMeasurementDSL.g:2775:2: ( (enumLiteral_0= 'hdd' ) | (enumLiteral_1= 'graphicsCard' ) | (enumLiteral_2= 'process' ) | (enumLiteral_3= 'monitor' ) | (enumLiteral_4= 'dut' ) )
            int alt40=5;
            switch ( input.LA(1) ) {
            case 66:
                {
                alt40=1;
                }
                break;
            case 67:
                {
                alt40=2;
                }
                break;
            case 68:
                {
                alt40=3;
                }
                break;
            case 69:
                {
                alt40=4;
                }
                break;
            case 70:
                {
                alt40=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 40, 0, input);

                throw nvae;
            }

            switch (alt40) {
                case 1 :
                    // InternalMeasurementDSL.g:2776:3: (enumLiteral_0= 'hdd' )
                    {
                    // InternalMeasurementDSL.g:2776:3: (enumLiteral_0= 'hdd' )
                    // InternalMeasurementDSL.g:2777:4: enumLiteral_0= 'hdd'
                    {
                    enumLiteral_0=(Token)match(input,66,FOLLOW_2); 

                    				current = grammarAccess.getEETComponentAccess().getHDDEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getEETComponentAccess().getHDDEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2784:3: (enumLiteral_1= 'graphicsCard' )
                    {
                    // InternalMeasurementDSL.g:2784:3: (enumLiteral_1= 'graphicsCard' )
                    // InternalMeasurementDSL.g:2785:4: enumLiteral_1= 'graphicsCard'
                    {
                    enumLiteral_1=(Token)match(input,67,FOLLOW_2); 

                    				current = grammarAccess.getEETComponentAccess().getGRAPHICS_CARDEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getEETComponentAccess().getGRAPHICS_CARDEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMeasurementDSL.g:2792:3: (enumLiteral_2= 'process' )
                    {
                    // InternalMeasurementDSL.g:2792:3: (enumLiteral_2= 'process' )
                    // InternalMeasurementDSL.g:2793:4: enumLiteral_2= 'process'
                    {
                    enumLiteral_2=(Token)match(input,68,FOLLOW_2); 

                    				current = grammarAccess.getEETComponentAccess().getPROCESSEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getEETComponentAccess().getPROCESSEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalMeasurementDSL.g:2800:3: (enumLiteral_3= 'monitor' )
                    {
                    // InternalMeasurementDSL.g:2800:3: (enumLiteral_3= 'monitor' )
                    // InternalMeasurementDSL.g:2801:4: enumLiteral_3= 'monitor'
                    {
                    enumLiteral_3=(Token)match(input,69,FOLLOW_2); 

                    				current = grammarAccess.getEETComponentAccess().getMONITOREnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getEETComponentAccess().getMONITOREnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalMeasurementDSL.g:2808:3: (enumLiteral_4= 'dut' )
                    {
                    // InternalMeasurementDSL.g:2808:3: (enumLiteral_4= 'dut' )
                    // InternalMeasurementDSL.g:2809:4: enumLiteral_4= 'dut'
                    {
                    enumLiteral_4=(Token)match(input,70,FOLLOW_2); 

                    				current = grammarAccess.getEETComponentAccess().getDUTEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getEETComponentAccess().getDUTEnumLiteralDeclaration_4());
                    			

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
    // $ANTLR end "ruleEETComponent"


    // $ANTLR start "ruleIPGEvent"
    // InternalMeasurementDSL.g:2819:1: ruleIPGEvent returns [Enumerator current=null] : ( (enumLiteral_0= 'cpuUsage' ) | (enumLiteral_1= 'ramUsage' ) ) ;
    public final Enumerator ruleIPGEvent() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2825:2: ( ( (enumLiteral_0= 'cpuUsage' ) | (enumLiteral_1= 'ramUsage' ) ) )
            // InternalMeasurementDSL.g:2826:2: ( (enumLiteral_0= 'cpuUsage' ) | (enumLiteral_1= 'ramUsage' ) )
            {
            // InternalMeasurementDSL.g:2826:2: ( (enumLiteral_0= 'cpuUsage' ) | (enumLiteral_1= 'ramUsage' ) )
            int alt41=2;
            int LA41_0 = input.LA(1);

            if ( (LA41_0==71) ) {
                alt41=1;
            }
            else if ( (LA41_0==72) ) {
                alt41=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 41, 0, input);

                throw nvae;
            }
            switch (alt41) {
                case 1 :
                    // InternalMeasurementDSL.g:2827:3: (enumLiteral_0= 'cpuUsage' )
                    {
                    // InternalMeasurementDSL.g:2827:3: (enumLiteral_0= 'cpuUsage' )
                    // InternalMeasurementDSL.g:2828:4: enumLiteral_0= 'cpuUsage'
                    {
                    enumLiteral_0=(Token)match(input,71,FOLLOW_2); 

                    				current = grammarAccess.getIPGEventAccess().getCPU_USAGEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getIPGEventAccess().getCPU_USAGEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2835:3: (enumLiteral_1= 'ramUsage' )
                    {
                    // InternalMeasurementDSL.g:2835:3: (enumLiteral_1= 'ramUsage' )
                    // InternalMeasurementDSL.g:2836:4: enumLiteral_1= 'ramUsage'
                    {
                    enumLiteral_1=(Token)match(input,72,FOLLOW_2); 

                    				current = grammarAccess.getIPGEventAccess().getRAM_USAGEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getIPGEventAccess().getRAM_USAGEEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "ruleIPGEvent"


    // $ANTLR start "ruleRAPLDomain"
    // InternalMeasurementDSL.g:2846:1: ruleRAPLDomain returns [Enumerator current=null] : ( (enumLiteral_0= 'package' ) | (enumLiteral_1= 'cores' ) | (enumLiteral_2= 'dram' ) | (enumLiteral_3= 'psys' ) ) ;
    public final Enumerator ruleRAPLDomain() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2852:2: ( ( (enumLiteral_0= 'package' ) | (enumLiteral_1= 'cores' ) | (enumLiteral_2= 'dram' ) | (enumLiteral_3= 'psys' ) ) )
            // InternalMeasurementDSL.g:2853:2: ( (enumLiteral_0= 'package' ) | (enumLiteral_1= 'cores' ) | (enumLiteral_2= 'dram' ) | (enumLiteral_3= 'psys' ) )
            {
            // InternalMeasurementDSL.g:2853:2: ( (enumLiteral_0= 'package' ) | (enumLiteral_1= 'cores' ) | (enumLiteral_2= 'dram' ) | (enumLiteral_3= 'psys' ) )
            int alt42=4;
            switch ( input.LA(1) ) {
            case 73:
                {
                alt42=1;
                }
                break;
            case 74:
                {
                alt42=2;
                }
                break;
            case 75:
                {
                alt42=3;
                }
                break;
            case 76:
                {
                alt42=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 42, 0, input);

                throw nvae;
            }

            switch (alt42) {
                case 1 :
                    // InternalMeasurementDSL.g:2854:3: (enumLiteral_0= 'package' )
                    {
                    // InternalMeasurementDSL.g:2854:3: (enumLiteral_0= 'package' )
                    // InternalMeasurementDSL.g:2855:4: enumLiteral_0= 'package'
                    {
                    enumLiteral_0=(Token)match(input,73,FOLLOW_2); 

                    				current = grammarAccess.getRAPLDomainAccess().getPACKAGEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getRAPLDomainAccess().getPACKAGEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2862:3: (enumLiteral_1= 'cores' )
                    {
                    // InternalMeasurementDSL.g:2862:3: (enumLiteral_1= 'cores' )
                    // InternalMeasurementDSL.g:2863:4: enumLiteral_1= 'cores'
                    {
                    enumLiteral_1=(Token)match(input,74,FOLLOW_2); 

                    				current = grammarAccess.getRAPLDomainAccess().getCORESEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getRAPLDomainAccess().getCORESEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMeasurementDSL.g:2870:3: (enumLiteral_2= 'dram' )
                    {
                    // InternalMeasurementDSL.g:2870:3: (enumLiteral_2= 'dram' )
                    // InternalMeasurementDSL.g:2871:4: enumLiteral_2= 'dram'
                    {
                    enumLiteral_2=(Token)match(input,75,FOLLOW_2); 

                    				current = grammarAccess.getRAPLDomainAccess().getDRAMEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getRAPLDomainAccess().getDRAMEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalMeasurementDSL.g:2878:3: (enumLiteral_3= 'psys' )
                    {
                    // InternalMeasurementDSL.g:2878:3: (enumLiteral_3= 'psys' )
                    // InternalMeasurementDSL.g:2879:4: enumLiteral_3= 'psys'
                    {
                    enumLiteral_3=(Token)match(input,76,FOLLOW_2); 

                    				current = grammarAccess.getRAPLDomainAccess().getPSYSEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getRAPLDomainAccess().getPSYSEnumLiteralDeclaration_3());
                    			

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
    // $ANTLR end "ruleRAPLDomain"


    // $ANTLR start "ruleNvidiaMetric"
    // InternalMeasurementDSL.g:2889:1: ruleNvidiaMetric returns [Enumerator current=null] : ( (enumLiteral_0= 'gpuPower' ) | (enumLiteral_1= 'gpuUtilization' ) ) ;
    public final Enumerator ruleNvidiaMetric() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2895:2: ( ( (enumLiteral_0= 'gpuPower' ) | (enumLiteral_1= 'gpuUtilization' ) ) )
            // InternalMeasurementDSL.g:2896:2: ( (enumLiteral_0= 'gpuPower' ) | (enumLiteral_1= 'gpuUtilization' ) )
            {
            // InternalMeasurementDSL.g:2896:2: ( (enumLiteral_0= 'gpuPower' ) | (enumLiteral_1= 'gpuUtilization' ) )
            int alt43=2;
            int LA43_0 = input.LA(1);

            if ( (LA43_0==77) ) {
                alt43=1;
            }
            else if ( (LA43_0==78) ) {
                alt43=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 43, 0, input);

                throw nvae;
            }
            switch (alt43) {
                case 1 :
                    // InternalMeasurementDSL.g:2897:3: (enumLiteral_0= 'gpuPower' )
                    {
                    // InternalMeasurementDSL.g:2897:3: (enumLiteral_0= 'gpuPower' )
                    // InternalMeasurementDSL.g:2898:4: enumLiteral_0= 'gpuPower'
                    {
                    enumLiteral_0=(Token)match(input,77,FOLLOW_2); 

                    				current = grammarAccess.getNvidiaMetricAccess().getGPU_POWEREnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getNvidiaMetricAccess().getGPU_POWEREnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2905:3: (enumLiteral_1= 'gpuUtilization' )
                    {
                    // InternalMeasurementDSL.g:2905:3: (enumLiteral_1= 'gpuUtilization' )
                    // InternalMeasurementDSL.g:2906:4: enumLiteral_1= 'gpuUtilization'
                    {
                    enumLiteral_1=(Token)match(input,78,FOLLOW_2); 

                    				current = grammarAccess.getNvidiaMetricAccess().getGPU_UTILEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getNvidiaMetricAccess().getGPU_UTILEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "ruleNvidiaMetric"


    // $ANTLR start "ruleLIKWIDEvent"
    // InternalMeasurementDSL.g:2916:1: ruleLIKWIDEvent returns [Enumerator current=null] : ( (enumLiteral_0= 'powerCores' ) | (enumLiteral_1= 'powerPkg' ) | (enumLiteral_2= 'powerRam' ) ) ;
    public final Enumerator ruleLIKWIDEvent() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2922:2: ( ( (enumLiteral_0= 'powerCores' ) | (enumLiteral_1= 'powerPkg' ) | (enumLiteral_2= 'powerRam' ) ) )
            // InternalMeasurementDSL.g:2923:2: ( (enumLiteral_0= 'powerCores' ) | (enumLiteral_1= 'powerPkg' ) | (enumLiteral_2= 'powerRam' ) )
            {
            // InternalMeasurementDSL.g:2923:2: ( (enumLiteral_0= 'powerCores' ) | (enumLiteral_1= 'powerPkg' ) | (enumLiteral_2= 'powerRam' ) )
            int alt44=3;
            switch ( input.LA(1) ) {
            case 79:
                {
                alt44=1;
                }
                break;
            case 80:
                {
                alt44=2;
                }
                break;
            case 81:
                {
                alt44=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 44, 0, input);

                throw nvae;
            }

            switch (alt44) {
                case 1 :
                    // InternalMeasurementDSL.g:2924:3: (enumLiteral_0= 'powerCores' )
                    {
                    // InternalMeasurementDSL.g:2924:3: (enumLiteral_0= 'powerCores' )
                    // InternalMeasurementDSL.g:2925:4: enumLiteral_0= 'powerCores'
                    {
                    enumLiteral_0=(Token)match(input,79,FOLLOW_2); 

                    				current = grammarAccess.getLIKWIDEventAccess().getPOWER_CORESEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getLIKWIDEventAccess().getPOWER_CORESEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2932:3: (enumLiteral_1= 'powerPkg' )
                    {
                    // InternalMeasurementDSL.g:2932:3: (enumLiteral_1= 'powerPkg' )
                    // InternalMeasurementDSL.g:2933:4: enumLiteral_1= 'powerPkg'
                    {
                    enumLiteral_1=(Token)match(input,80,FOLLOW_2); 

                    				current = grammarAccess.getLIKWIDEventAccess().getPOWER_PKGEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getLIKWIDEventAccess().getPOWER_PKGEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMeasurementDSL.g:2940:3: (enumLiteral_2= 'powerRam' )
                    {
                    // InternalMeasurementDSL.g:2940:3: (enumLiteral_2= 'powerRam' )
                    // InternalMeasurementDSL.g:2941:4: enumLiteral_2= 'powerRam'
                    {
                    enumLiteral_2=(Token)match(input,81,FOLLOW_2); 

                    				current = grammarAccess.getLIKWIDEventAccess().getPOWER_RAMEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getLIKWIDEventAccess().getPOWER_RAMEnumLiteralDeclaration_2());
                    			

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
    // $ANTLR end "ruleLIKWIDEvent"


    // $ANTLR start "rulePCMEvent"
    // InternalMeasurementDSL.g:2951:1: rulePCMEvent returns [Enumerator current=null] : ( (enumLiteral_0= 'cpuCycles' ) | (enumLiteral_1= 'packageEnergy' ) ) ;
    public final Enumerator rulePCMEvent() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMeasurementDSL.g:2957:2: ( ( (enumLiteral_0= 'cpuCycles' ) | (enumLiteral_1= 'packageEnergy' ) ) )
            // InternalMeasurementDSL.g:2958:2: ( (enumLiteral_0= 'cpuCycles' ) | (enumLiteral_1= 'packageEnergy' ) )
            {
            // InternalMeasurementDSL.g:2958:2: ( (enumLiteral_0= 'cpuCycles' ) | (enumLiteral_1= 'packageEnergy' ) )
            int alt45=2;
            int LA45_0 = input.LA(1);

            if ( (LA45_0==82) ) {
                alt45=1;
            }
            else if ( (LA45_0==83) ) {
                alt45=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 45, 0, input);

                throw nvae;
            }
            switch (alt45) {
                case 1 :
                    // InternalMeasurementDSL.g:2959:3: (enumLiteral_0= 'cpuCycles' )
                    {
                    // InternalMeasurementDSL.g:2959:3: (enumLiteral_0= 'cpuCycles' )
                    // InternalMeasurementDSL.g:2960:4: enumLiteral_0= 'cpuCycles'
                    {
                    enumLiteral_0=(Token)match(input,82,FOLLOW_2); 

                    				current = grammarAccess.getPCMEventAccess().getCPU_CYCLESEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getPCMEventAccess().getCPU_CYCLESEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMeasurementDSL.g:2967:3: (enumLiteral_1= 'packageEnergy' )
                    {
                    // InternalMeasurementDSL.g:2967:3: (enumLiteral_1= 'packageEnergy' )
                    // InternalMeasurementDSL.g:2968:4: enumLiteral_1= 'packageEnergy'
                    {
                    enumLiteral_1=(Token)match(input,83,FOLLOW_2); 

                    				current = grammarAccess.getPCMEventAccess().getPACKAGE_ENERGYEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getPCMEventAccess().getPACKAGE_ENERGYEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "rulePCMEvent"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x00000000000FC000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0010000000000002L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000080000000000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000400000000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000008000002L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000040000000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x000000E000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000000012L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x1800000000000070L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000400000002L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0xE000000000000000L,0x0000000000000003L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000001400000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x000000C000000002L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000008000000002L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000000000000000L,0x000000000000007CL});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000180L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000000000000000L,0x0000000000001E00L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000000000000000L,0x0000000000006000L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000000000000000L,0x0000000000038000L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000000000000000L,0x00000000000C0000L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000100000000000L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0001800000000000L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0x0004000000000000L});
    public static final BitSet FOLLOW_47 = new BitSet(new long[]{0x0004000000000002L});
    public static final BitSet FOLLOW_48 = new BitSet(new long[]{0x0002000000000000L});
    public static final BitSet FOLLOW_49 = new BitSet(new long[]{0x0002000000000002L});
    public static final BitSet FOLLOW_50 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_51 = new BitSet(new long[]{0x0000800000000002L});
    public static final BitSet FOLLOW_52 = new BitSet(new long[]{0x0008000000000002L});
    public static final BitSet FOLLOW_53 = new BitSet(new long[]{0x0040000000000000L});
    public static final BitSet FOLLOW_54 = new BitSet(new long[]{0x0020000000000000L});
    public static final BitSet FOLLOW_55 = new BitSet(new long[]{0x0400000000000000L});
    public static final BitSet FOLLOW_56 = new BitSet(new long[]{0x0400000000000002L});
    public static final BitSet FOLLOW_57 = new BitSet(new long[]{0x0080000000000000L});
    public static final BitSet FOLLOW_58 = new BitSet(new long[]{0x0300000000000000L});
    public static final BitSet FOLLOW_59 = new BitSet(new long[]{0x0200000400000000L});

}