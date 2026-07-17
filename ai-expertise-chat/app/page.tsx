import Indicator from "./Indicator";
import AIMessage from "./AIMessage";
import Message from "./Message";
import Header from "./Header";
import Footer from "./Footer";

export default function Home() {
  return (
    <>
      {/* Header */}
      <Header/>

      {/* Chat Area */}
      <main className="flex-1 overflow-y-auto p-margin-mobile flex flex-col gap-md bg-surface-bright pb-[80px]">

        {/* Welcome Message (AI) */}
        <AIMessage msg="Merhaba, ben bir Yapay Zeka Gayrimenkul Uzmanıyım. Sizin için fiyat detaylarını analiz edebilirim. Lütfen gayrimenkul hakkında detaylı bilgi verin." />

        {/* User Message */}
        <Message msg ="Cekmekoyde 2+1, 3.kat, 75 metrekare Alemdag mahallesi"/>

        {/* AI Message */}
        <AIMessage msg="Analizimiz sonucunda, 75 metrekarelik taşınmazın satış fiyatı 525.000 TL olarak belirlenmiştir. Bu tutar, taşınmazın konumuna ve metre karesine göre hesaplanmıştır. Aralıkta bulunan diğer bir taşınmazın 90 metrekarelik olduğu görülmektedir. Bu taşınmazın fiyatı da aynıdır; 6.300.000 TL. Toplamda 2+1 dairelerden oluşmaktadır ve hem Çekmeköy'de hem de Taşdelen Mahallesi'nde satılmaktadır. Bu taşınmazların metre karesine göre fiyatları analiz edildiğinde, her biri için 63.000 TL/ m²'luk bir fiyat çıktığı görülmektedir. Ayrıca Çekmeköy'de diğer bir taşınmazın bulunması da önemlidir. 2+1 odalı bu taşınmazın fiyatı daha azdır; 5.250.000 TL. Ancak metre karesi de daha düşüktür; 75 m²'dir. Bu analiz, taşınmazların metre karesine ve konumuna bağlı olarak farklı fiyatları olduğunu göstermektedir. Bu nedenle fiyatlar arasında karşılaştırma yapılabilir ancak yatırım veya satın alma kararı verilirken diğer faktörlerin yanı sıra uzman görüşü alınmalıdır. Bu analiz, yalnızca sunulan veriler temelinde gerçekleştirilmiştir ve herhangi bir yatırım veya finansal tavsiye içermemektedir. Bu analiz tamamen bağımsız olarak gerçekleştirilmiştir ve herhangi bir çıkar ilişkisine dayanmamaktadır." />


        {/* Typing Indicator (AI) */}
        <Indicator/>
        
      </main>

      {/* Input Bar */}
      <Footer/>
    </>
  );
}