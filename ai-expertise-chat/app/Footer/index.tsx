export default function Footer() {
    return (
      <footer className="fixed bottom-0 left-0 w-full bg-surface shadow-[0px_-4px_20px_rgba(0,82,147,0.05)] p-margin-mobile pb-[max(16px,env(safe-area-inset-bottom))] shrink-0 z-50">
        <form className="flex items-center gap-sm bg-surface-container-lowest border border-outline-variant rounded-full p-1 pl-4 focus-within:border-primary focus-within:ring-1 focus-within:ring-primary/20 transition-all">
          <input className="flex-1 bg-transparent border-none focus:ring-0 text-on-surface font-body-md placeholder-on-surface-variant/70 p-0 m-0" placeholder="Ask about estate prices..." type="text" />
            <button 
              aria-label="Send message" 
              className="bg-primary hover:bg-primary-container text-on-primary w-10 h-10 rounded-full flex items-center justify-center transition-colors shrink-0 p-0" 
              type="submit"
            >
              <svg 
                xmlns="http://www.w3.org/2000/svg" 
                viewBox="0 -960 960 960" 
                className="w-5 h-5 fill-current ml-1"
              >
                <path d="M120-160v-640l760 320-760 320Zm80-120 474-200-474-200v140l240 60-240 60v140Zm0 0v-400 400Z"/>
              </svg>
            </button>
        </form>
      </footer>
    )
}