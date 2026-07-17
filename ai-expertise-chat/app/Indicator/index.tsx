export default function Indicator()  {
    return (
        <div className="flex gap-sm">
            <img alt="AI Avatar" className="w-8 h-8 rounded-full border border-surface-variant shrink-0 mt-1" src="https://lh3.googleusercontent.com/aida/AP1WRLvjpwA69fDg4UhVCGf2tg5bgVod92MSHrw__1gvuum_7qQlVTULY9pVzIzjywEPAnMZh-bJRYxYmTfdi626Z23ajYqNjsKvQO3qg2y12Ymw4fvvgg3agnGFj3bd9ICM5OuFc7crse4VkTqlpveOnoLfPrfUCzUtcuev0vY8mVIO0mVncoERXM2w6kT07-NdMqZ0lS3rWaR79ze-VMvQo3i4-spE0n1sv0OanLuriwSObR-C06-e_BRIkfge" />
            <div className="bg-primary-fixed text-on-primary-fixed p-sm rounded-xl rounded-tl-none shadow-[0px_4px_20px_rgba(0,82,147,0.05)] flex items-center gap-1">
                <span className="w-1.5 h-1.5 bg-primary rounded-full animate-bounce" style={{ animationDelay: "0ms" }}></span>
                <span className="w-1.5 h-1.5 bg-primary rounded-full animate-bounce" style={{ animationDelay: "150ms" }}></span>
                <span className="w-1.5 h-1.5 bg-primary rounded-full animate-bounce" style={{ animationDelay: "300ms" }}></span>
            </div>
        </div>
    )
}