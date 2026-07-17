export default function Header() {
    return (
    <header className="bg-surface shadow-sm sticky top-0 z-50 px-margin-mobile py-sm flex items-center justify-between shrink-0">
        <div className="flex items-center gap-sm">
          <img 
            alt="Nordic AI Logo" 
            className="w-10 h-10 object-contain rounded-full border border-surface-variant" 
            src="https://lh3.googleusercontent.com/aida/AP1WRLvjpwA69fDg4UhVCGf2tg5bgVod92MSHrw__1gvuum_7qQlVTULY9pVzIzjywEPAnMZh-bJRYxYmTfdi626Z23ajYqNjsKvQO3qg2y12Ymw4fvvgg3agnGFj3bd9ICM5OuFc7crse4VkTqlpveOnoLfPrfUCzUtcuev0vY8mVIO0mVncoERXM2w6kT07-NdMqZ0lS3rWaR79ze-VMvQo3i4-spE0n1sv0OanLuriwSObR-C06-e_BRIkfge" 
          />
          <h1 className="font-headline-md text-primary m-0">AI Estate Expert</h1>
        </div>
    </header>
    )
}