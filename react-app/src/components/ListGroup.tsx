import { useState } from "react";
import { Fragment } from "react/jsx-runtime";

interface Props {
  items: string[];
  heading: string;
  //{item: string}=>void
  onSelectItem: (item: string) => void;
}
function ListGroup({ items, heading, onSelectItem }: Props) {
  /*function ListGroup(props: Props) { */
  /*function ListGroup() { */
  /*return (
   <div>
      <h1>List</h1>
      <ul className="list-group">
        <li className="list-group-item">An item</li>
        <li className="list-group-item">A second item</li>
        <li className="list-group-item">A third item</li>
        <li className="list-group-item">A fourth item</li>
        <li className="list-group-item">And a fifth one</li>
        <li className="list-group-item">And a sixth one</li>
      </ul>
    </div > */

  /* <Fragment>
      <h1>List</h1>
      <ul className="list-group">
        <li className="list-group-item">An item</li>
        <li className="list-group-item">A second item</li>
        <li className="list-group-item">A third item</li>
        <li className="list-group-item">A fourth item</li>
        <li className="list-group-item">And a fifth one</li>
        <li className="list-group-item">And a sixth one</li>
      </ul>
    </Fragment>
    */
  /*  <>
      <h1>List</h1>
      <ul className="list-group">
        <li className="list-group-item">An item</li>
        <li className="list-group-item">A second item</li>
        <li className="list-group-item">A third item</li>
        <li className="list-group-item">A fourth item</li>
        <li className="list-group-item">And a fifth one</li>
        <li className="list-group-item">And a sixth one</li>
      </ul>
    </> */

  //let items = ["New York", "New Jersey"];
  // items = [];

  /* function getMessage() {
    return items.length === 0 && <h1> List is Empty</h1>;
  }*/

  //Event Handler Hook
  const handleClick = (event: React.MouseEvent) => console.log(event);
  // let selectedIndex = 0; //just local variable react is not aware of it
  //Hook  const arr[] =setState
  const [selectedIndex, setSelectedIndex] = useState(-1); //selectedIndex is a state Variable -we are telling react our componnent has state which can change

  const [name, setName] = useState("");

  //arr[0]  variable selectedIndex
  //arr[1] updater function
  //State management to update selected index

  return (
    <>
      <h1>List {heading}</h1>
      {/*items.length === 0 ? <h1> List is emptry</h1> : null */}
      {/*items.length === 0 && <h1> List is emptry</h1> */}
      {/*getMessage() */}
      <ul className="list-group">
        {items.map((item, index) => (
          <li
            // className="list-group-item Active active"
            /* className={
              selectedIndex === index
                ? "list-group-item Active active"
                : "list-group-item"
            } */
            className={
              selectedIndex === index
                ? "list-group-item Active active"
                : "list-group-item"
            }
            key={index}
            /* onClick={() => console.log(item, index)} */
            /* onClick={handleClick} */
            onClick={() => {
              setSelectedIndex(index);

              onSelectItem(item);
            }}
          >
            {item}
          </li>
        ))}
      </ul>
    </>
  );
}
export default ListGroup;
