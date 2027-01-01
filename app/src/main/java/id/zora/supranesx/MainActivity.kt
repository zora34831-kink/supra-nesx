package id.zora.supranesx
import android.app.Activity
import android.os.Bundle
import android.content.Context
import android.graphics.*
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
 private val paper=Color.rgb(255,246,224); private val ink=Color.rgb(24,24,22)
 private val lime=Color.rgb(194,242,91); private val yellow=Color.rgb(255,211,65)
 private val blue=Color.rgb(126,205,239); private val coral=Color.rgb(255,133,112); private val purple=Color.rgb(177,158,244)
 private lateinit var prefs:android.content.SharedPreferences; private var user=""; private var toolTab=0
 private fun dp(n:Int)=(n*resources.displayMetrics.density).toInt()
 private fun bg(c:Int)=GradientDrawable().apply{setColor(c);cornerRadius=dp(22).toFloat();setStroke(dp(3),ink)}
 private fun t(s:String,z:Float,c:Int=ink)=TextView(this).apply{text=s;textSize=z;setTextColor(c);typeface=Typeface.create("sans-serif-condensed",Typeface.BOLD);gravity=Gravity.CENTER_VERTICAL}
 private fun panel(c:Int=Color.WHITE)=LinearLayout(this).apply{orientation=1;setPadding(dp(13),dp(13),dp(13),dp(13));background=bg(c);elevation=dp(3).toFloat()}
 private fun btn(s:String,c:Int,run:()->Unit)=Button(this).apply{text=s;textSize=15f;setTextColor(ink);typeface=Typeface.DEFAULT_BOLD;background=bg(c);setOnClickListener{run()}}
 override fun onCreate(b:Bundle?){super.onCreate(b);window.statusBarColor=paper;window.navigationBarColor=paper
 @Suppress("DEPRECATION") window.decorView.systemUiVisibility=View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
 prefs=getSharedPreferences("supra_nesx",Context.MODE_PRIVATE);user=prefs.getString("user","")?:"";if(user.isBlank())landing() else app("HOME")}
 private fun landing(){
  val sc=ScrollView(this).apply{setBackgroundColor(paper);isFillViewport=true}
  val p=LinearLayout(this).apply{orientation=1;setPadding(dp(17),dp(18),dp(17),dp(24))}
  val top=LinearLayout(this).apply{gravity=Gravity.CENTER_VERTICAL;setPadding(dp(14),dp(8),dp(12),dp(8));background=bg(Color.WHITE)}
  val dot=View(this).apply{background=GradientDrawable().apply{shape=1;setColor(lime);setStroke(dp(2),ink)}}
  top.addView(dot,LinearLayout.LayoutParams(dp(13),dp(13)));top.addView(t("  SUPRA NESX SYSTEM",15f),LinearLayout.LayoutParams(0,-2,1f))
  top.addView(t("ONLINE",11f).apply{background=bg(lime);setPadding(dp(9),dp(5),dp(9),dp(5))})
  p.addView(top,LinearLayout.LayoutParams(-1,dp(56)))
  val hero=FrameLayout(this).apply{background=GradientDrawable(GradientDrawable.Orientation.TL_BR,intArrayOf(0xff72c5d3.toInt(),0xffa2dba9.toInt(),0xff5b9fc1.toInt())).apply{cornerRadius=dp(28).toFloat();setStroke(dp(4),ink)};clipToOutline=true}
  hero.addView(Art(),FrameLayout.LayoutParams(-1,-1))
  val words=LinearLayout(this).apply{orientation=1;gravity=Gravity.BOTTOM;setPadding(dp(17),0,0,dp(15))}
  words.addView(t("SUPRA NESX",31f,Color.WHITE).apply{setShadowLayer(4f,2f,3f,ink)})
  words.addView(t("NEO-BRUTALISM  •  OFFICIAL VISUAL",10f,yellow))
  hero.addView(words,FrameLayout.LayoutParams(-1,-1))
  p.addView(hero,LinearLayout.LayoutParams(-1,dp(205)).apply{topMargin=dp(22)})
  val promo=panel(lime).apply{orientation=0;gravity=Gravity.CENTER_VERTICAL}
  val pw=LinearLayout(this).apply{orientation=1}
  pw.addView(t("SUPRA NESX  //  WELCOME",10f).apply{background=bg(paper);setPadding(dp(8),dp(5),dp(8),dp(5))})
  pw.addView(t("WELCOME TO\nYOUR SPACE",24f).apply{setPadding(0,dp(8),0,dp(3))})
  pw.addView(t("Explore  •  Create  •  Control",11f))
  promo.addView(pw,LinearLayout.LayoutParams(0,-2,1f));promo.addView(t("✦",48f,coral).apply{gravity=Gravity.CENTER},LinearLayout.LayoutParams(dp(65),dp(90)))
  p.addView(promo,LinearLayout.LayoutParams(-1,dp(125)).apply{topMargin=dp(25);leftMargin=dp(10);rightMargin=dp(10)})
  p.addView(t("SUPRA NESX",43f).apply{gravity=Gravity.CENTER;typeface=Typeface.create("sans-serif-black",Typeface.BOLD);setShadowLayer(2f,2f,3f,lime);setPadding(0,dp(18),0,0)})
  p.addView(t("PLAYFUL NEO-BRUTALISM EDITION",11f).apply{gravity=Gravity.CENTER;background=bg(yellow);setPadding(dp(15),dp(7),dp(15),dp(7));layoutParams=LinearLayout.LayoutParams(-2,dp(40)).apply{gravity=Gravity.CENTER;bottomMargin=dp(24)}})
  val row=LinearLayout(this).apply{orientation=0}
  listOf(Triple("ϟ","INSTANT","Fast response"),Triple("⬟","SECURE","Protected access"),Triple("✦","STABLE","Smooth system")).forEachIndexed{i,a->
   val tile=panel().apply{gravity=Gravity.CENTER;setPadding(dp(5),dp(10),dp(5),dp(10))}
   tile.addView(t(a.first,26f).apply{gravity=Gravity.CENTER;background=bg(listOf(yellow,lime,blue)[i]);setPadding(dp(13),dp(8),dp(13),dp(8))})
   tile.addView(t(a.second,12f).apply{gravity=Gravity.CENTER;setPadding(0,dp(8),0,dp(2))})
   tile.addView(t(a.third,9f,Color.DKGRAY).apply{gravity=Gravity.CENTER})
   row.addView(tile,LinearLayout.LayoutParams(0,dp(122),1f).apply{marginEnd=if(i<2)dp(8) else 0})
  };p.addView(row)
  p.addView(btn("➜   SIGN IN",lime){login()},LinearLayout.LayoutParams(-1,dp(74)).apply{topMargin=dp(27);bottomMargin=dp(16)})
  val links=LinearLayout(this).apply{orientation=0}
  listOf(Triple("➤","OFFICIAL CHANNEL","@SUPRANESX"),Triple("★","OWNER","@ZORADEV")).forEachIndexed{i,a->
   val box=panel().apply{orientation=0;gravity=Gravity.CENTER_VERTICAL;setPadding(dp(9),dp(9),dp(6),dp(9))}
   box.addView(t(a.first,22f).apply{background=bg(if(i==0)blue else coral);setPadding(dp(8),dp(7),dp(8),dp(7))})
   val tx=LinearLayout(this).apply{orientation=1;setPadding(dp(6),0,0,0)}
   tx.addView(t(a.second,10f));tx.addView(t(a.third,9f,Color.DKGRAY));box.addView(tx)
   links.addView(box,LinearLayout.LayoutParams(0,dp(80),1f).apply{marginEnd=if(i==0)dp(8) else 0})
  };p.addView(links)
  p.addView(btn("➤   JOIN SUPRA NESX CHANNEL   ↗",purple){Toast.makeText(this,"Link channel belum diatur.",Toast.LENGTH_SHORT).show()},LinearLayout.LayoutParams(-1,dp(65)).apply{topMargin=dp(18)})
  p.addView(t("SUPRA NESX  •  VERSION 1.0.6",9f,Color.DKGRAY).apply{gravity=Gravity.CENTER;setPadding(0,dp(15),0,0)})
  sc.addView(p);setContentView(sc)
 }
 private inner class Art:View(this){val q=Paint(3);override fun onDraw(c:Canvas){val w=width.toFloat();val h=height.toFloat();q.style=Paint.Style.STROKE;q.strokeWidth=dp(5).toFloat();q.color=0x55ffffff;c.drawCircle(w*.25f,h*.3f,dp(45).toFloat(),q);c.drawCircle(w*.25f,h*.3f,dp(60).toFloat(),q);q.style=Paint.Style.FILL;q.color=0xff303b4b.toInt();c.drawRoundRect(w*.5f,h*.03f,w*.96f,h*.7f,dp(38).toFloat(),dp(38).toFloat(),q);q.color=0xff477b58.toInt();c.drawOval(w*.53f,h*.4f,w*.9f,h*1.05f,q);q.color=0xffffd5ad.toInt();c.drawCircle(w*.72f,h*.58f,dp(34).toFloat(),q);q.color=ink;c.drawArc(w*.64f,h*.48f,w*.8f,h*.66f,190f,155f,false,q);q.color=blue;c.drawRect(0f,h*.94f,w,h,q);q.color=coral;c.drawRect(0f,h*.96f,w*.4f,h,q)}}
 private fun login(){
  val p=LinearLayout(this).apply{orientation=1;gravity=Gravity.CENTER;setPadding(dp(22),dp(22),dp(22),dp(22));setBackgroundColor(paper)}
  p.addView(t("SUPRA NESX",38f).apply{gravity=Gravity.CENTER});p.addView(t("SIGN IN TO CONTINUE",11f).apply{gravity=Gravity.CENTER;setPadding(0,dp(10),0,dp(25))})
  val box=panel();val name=EditText(this).apply{hint="Username";isSingleLine=true;background=bg(paper);setPadding(dp(12),dp(10),dp(12),dp(10))}
  val pass=EditText(this).apply{hint="Password";isSingleLine=true;inputType=129;background=bg(paper);setPadding(dp(12),dp(10),dp(12),dp(10))}
  box.addView(name,LinearLayout.LayoutParams(-1,dp(52)).apply{bottomMargin=dp(10)});box.addView(pass,LinearLayout.LayoutParams(-1,dp(52)).apply{bottomMargin=dp(14)})
  box.addView(btn("SIGN IN",lime){val n=name.text.toString().trim();if(n.isEmpty()||pass.text.isNullOrEmpty())Toast.makeText(this,"Isi username dan password.",0).show() else{user=n;prefs.edit().putString("user",n).apply();app("HOME")}},LinearLayout.LayoutParams(-1,dp(55)))
  box.addView(t("Login ini masih lokal di perangkat.",11f,Color.DKGRAY));p.addView(box)
  p.addView(btn("←  BACK",yellow){landing()},LinearLayout.LayoutParams(-1,dp(55)).apply{topMargin=dp(16)});setContentView(p)
 }
 private fun toolContent():LinearLayout {
  val content=LinearLayout(this).apply{orientation=1;setPadding(dp(16),dp(18),dp(16),dp(18));background=bg(Color.WHITE)}
  when(toolTab){
   0->{
    content.addView(t("DOWNLOAD CENTER",21f))
    content.addView(t("Unduh file melalui tautan yang kamu masukkan.",12f,Color.DKGRAY).apply{setPadding(0,dp(6),0,dp(16))})
    val link=EditText(this).apply{hint="Tempel tautan di sini";isSingleLine=true;inputType=android.text.InputType.TYPE_TEXT_VARIATION_URI;background=bg(paper);setPadding(dp(12),dp(10),dp(12),dp(10))}
    content.addView(link,LinearLayout.LayoutParams(-1,dp(54)))
    content.addView(btn("PERIKSA TAUTAN",lime){val v=link.text.toString().trim();if(v.startsWith("https://")||v.startsWith("http://"))Toast.makeText(this,"Tautan diterima. Mesin downloader belum dihubungkan.",Toast.LENGTH_LONG).show() else Toast.makeText(this,"Masukkan tautan HTTP atau HTTPS yang valid.",Toast.LENGTH_SHORT).show()},LinearLayout.LayoutParams(-1,dp(54)).apply{topMargin=dp(12)})
    content.addView(t("Status: downloader belum terhubung ke layanan unduhan.",10f,Color.DKGRAY).apply{setPadding(0,dp(12),0,0)})
   }
   1->{
    content.addView(t("TENTANG SUPRA NESX",21f))
    content.addView(t("SUPRA NESX adalah ruang utilitas digital dengan tampilan Neo-Brutalism. Aplikasi ini dikembangkan oleh ZORADEV.",14f).apply{setPadding(0,dp(12),0,dp(15))})
    content.addView(t("INFORMASI APLIKASI",12f).apply{setPadding(0,dp(8),0,dp(6))})
    listOf("Nama aplikasi  •  SUPRA NESX","Versi  •  1.0.6","Developer  •  ZORADEV","Platform  •  Android Native").forEach{content.addView(t(it,13f).apply{setPadding(dp(10),dp(10),dp(10),dp(10));background=bg(paper);layoutParams=LinearLayout.LayoutParams(-1,dp(44)).apply{bottomMargin=dp(7)}})}
   }
   2->{
    content.addView(t("ETALASE JUALAN",21f))
    content.addView(t("Tempat menampilkan produk dan layanan.",12f,Color.DKGRAY).apply{setPadding(0,dp(6),0,dp(15))})
    listOf(Triple("JASA PEMBUATAN WEBSITE","Website profil, landing page, dan kebutuhan digital.",blue),Triple("JASA DIGITAL","Layanan digital sesuai kesepakatan.",yellow),Triple("KATALOG PRODUK","Daftar produk akan ditampilkan di sini.",lime)).forEach{a->val tile=panel(a.third);tile.addView(t(a.first,15f));tile.addView(t(a.second,11f).apply{setPadding(0,dp(5),0,0)});content.addView(tile,LinearLayout.LayoutParams(-1,-2).apply{bottomMargin=dp(10)})}
   }
   else->{
    content.addView(t("PUSAT PROMOSI",21f))
    content.addView(t("Informasi promosi dan pengumuman SUPRA NESX.",12f,Color.DKGRAY).apply{setPadding(0,dp(6),0,dp(15))})
    val tile=panel(purple);tile.addView(t("PROMO & UPDATE",18f));tile.addView(t("Belum ada kampanye aktif. Informasi terbaru akan muncul di halaman ini.",13f).apply{setPadding(0,dp(8),0,0)});content.addView(tile)
    content.addView(t("Pastikan informasi promosi diperiksa sebelum melakukan transaksi.",11f,Color.DKGRAY).apply{setPadding(0,dp(14),0,0)})
   }
  }
  return content
 }
 private fun app(page:String){
  val root=LinearLayout(this).apply{orientation=1;setBackgroundColor(paper)}
  val body=LinearLayout(this).apply{orientation=1;setPadding(dp(18),dp(22),dp(18),dp(20))}
  body.addView(t("SUPRA NESX",29f))
  body.addView(t(if(page=="TOOLS")"TOOLS CENTER  •  SWIPE LEFT / RIGHT" else "CONTROL CENTER  •  $page",11f).apply{setPadding(0,dp(7),0,dp(18))})
  if(page=="TOOLS"){
   val labels=listOf("DOWNLOADER","TENTANG","JUALAN","PROMOSI")
   val strip=HorizontalScrollView(this).apply{isHorizontalScrollBarEnabled=false;clipToPadding=false}
   val tabs=LinearLayout(this).apply{orientation=0}
   labels.forEachIndexed{i,label->tabs.addView(btn(label,if(i==toolTab)yellow else Color.WHITE){toolTab=i;app("TOOLS")},LinearLayout.LayoutParams(-2,dp(48)).apply{marginEnd=dp(8)})}
   strip.addView(tabs);body.addView(strip,LinearLayout.LayoutParams(-1,dp(54)))
   val panel=toolContent()
   body.addView(panel,LinearLayout.LayoutParams(-1,0,1f).apply{topMargin=dp(12)})
   var downX=0f;var downY=0f
   panel.setOnTouchListener{_,e->
    when(e.action){
     android.view.MotionEvent.ACTION_DOWN->{downX=e.x;downY=e.y;true}
     android.view.MotionEvent.ACTION_UP->{val dx=e.x-downX;val dy=e.y-downY;if(kotlin.math.abs(dx)>dp(55)&&kotlin.math.abs(dx)>kotlin.math.abs(dy)){toolTab=(toolTab+if(dx<0)1 else 3)%4;app("TOOLS")};true}
     else->true
    }
   }
  }else{
   val box=panel(if(page=="PROFIL")coral else Color.WHITE)
   when(page){"HOME"->{box.addView(t("HALO, ${user.uppercase()}",22f));box.addView(t("Your space. Your control.",13f))};"ALAT"->box.addView(t("ALAT / UTILITIES",20f));else->{box.addView(t(user.uppercase(),22f));box.addView(btn("KELUAR",yellow){prefs.edit().remove("user").apply();user="";landing()})}}
   body.addView(box,LinearLayout.LayoutParams(-1,0,1f))
  }
  root.addView(body,LinearLayout.LayoutParams(-1,0,1f))
  val nav=LinearLayout(this).apply{orientation=0;setPadding(dp(5),dp(7),dp(5),dp(7));background=bg(Color.WHITE)}
  listOf("HOME","ALAT","TOOLS","PROFIL").forEach{item->nav.addView(btn(item,if(item==page)yellow else Color.WHITE){app(item)},LinearLayout.LayoutParams(0,dp(48),1f).apply{marginStart=dp(3);marginEnd=dp(3)})}
  root.addView(nav);setContentView(root)
 }
}
