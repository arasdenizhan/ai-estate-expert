type MessageProps = {
    msg: string
}

export default function Message (props: MessageProps) {
    return (
        <div className="flex justify-end gap-sm">
          <div className="bg-secondary-fixed text-on-secondary-fixed p-sm rounded-xl rounded-tr-none max-w-[85%] shadow-[0px_4px_20px_rgba(0,82,147,0.05)]">
            <p className="font-body-md">{props.msg}</p>
          </div>
        </div>
    )
}