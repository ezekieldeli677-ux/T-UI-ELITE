package ohi.andre.consolelauncher.commands.main.raw;
import ohi.andre.consolelauncher.R;
import ohi.andre.consolelauncher.commands.CommandAbstraction;
import ohi.andre.consolelauncher.commands.ExecutePack;
import ohi.andre.consolelauncher.managers.EliteProfileGate;
public class profile implements CommandAbstraction {
 @Override public String exec(ExecutePack p) { String action=p.getString(); if("status".equalsIgnoreCase(action)) return EliteProfileGate.isGuest((android.app.Activity)p.context) ? "Session: guest" : "Profile: "+EliteProfileGate.displayName((android.app.Activity)p.context); if("logout".equalsIgnoreCase(action)){ EliteProfileGate.endSession(); return "Session ended. Restart T-UI to choose a profile.";} return "Usage: profile status | profile logout"; }
 @Override public int[] argType(){return new int[]{PLAIN_TEXT};} @Override public int priority(){return 15;} @Override public int helpRes(){return R.string.help_elite_profile;} @Override public String onArgNotFound(ExecutePack p,int i){return null;} @Override public String onNotArgEnough(ExecutePack p,int n){return "Usage: profile status | profile logout";}
}
